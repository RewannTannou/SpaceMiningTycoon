package ui;

import javafx.animation.FadeTransition;
import javafx.application.Platform;
import javafx.scene.layout.StackPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.util.Duration;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.CompletableFuture;


/**
 * <p>
 * VideoLayer représente une couche vidéo superposable dans l'interface (BACKGROUND ou FOREGROUND),
 * capable d'afficher un MediaView :
 * </p>
 *
 * <ul>
 *     <li>Chargement et préchargement asynchrones</li>
 *     <li>Mise en cache globale des {@link Media} et {@link MediaPlayer}</li>
 *     <li>Référencement intelligent pour libérer la mémoire lorsqu'une vidéo n'est plus utilisée</li>
 *     <li>Transitions d'opacité (fade-in / fade-out)</li>
 *     <li>Lecture synchronisée avec JavaFX Application Thread</li>
 * </ul>
 */
public class VideoLayer {

    /**
     * Type de couche vidéo, définissant l'ordre d'empilement dans le parent :
     * <ul>
     *     <li>{@code BACKGROUND} : insérée derrière les éléments UI</li>
     *     <li>{@code FOREGROUND} : ajoutée au-dessus de l'UI</li>
     * </ul>
     */
    public enum Type { BACKGROUND, FOREGROUND }

    // ---- CACHE GLOBAL ----

    /** Cache des objets Media déjà chargés, indexés par nom normalisé. */
    private static final Map<String, Media> mediaCache = Collections.synchronizedMap(new HashMap<>());

    /** Cache des MediaPlayer avec comptage de références (optimisation mémoire). */
    private static final Map<String, CachedPlayer> playerCache = Collections.synchronizedMap(new HashMap<>());

    /** Thread pool utilisé pour le préchargement asynchrone. */
    private static final ExecutorService preloadExecutor = Executors.newFixedThreadPool(2);

    private final String videoName;
    private final MediaPlayer player;
    private final MediaView view;
    private final StackPane parent;
    private final Type type;

    /**
     * Structure interne représentant un MediaPlayer mis en cache avec compteur de références.
     * Lorsqu'aucune instance VideoLayer ne l'utilise plus, il peut être correctement libéré.
     */
    private static class CachedPlayer {
        final MediaPlayer player;
        final AtomicInteger refCount = new AtomicInteger(1);

        CachedPlayer(MediaPlayer player) {
            this.player = player;
        }

        /** Incrémente le nombre d'utilisateurs actifs. */
        void increment() { refCount.incrementAndGet(); }

        /**
         * Décrémente le compteur et retourne la valeur résiduelle.
         * @return nouvelle valeur du compteur
         */
        int decrement() { return refCount.decrementAndGet(); }
    }

    /**
     * <p>
     * Construit une VideoLayer, récupérant ou créant les caches nécessaires,
     * initialise la MediaView puis déclenche automatiquement la lecture lorsque la vidéo est prête.
     * </p>
     *
     * @param parent    conteneur StackPane dans lequel la vidéo est ajoutée
     * @param videoName nom du fichier vidéo dans /assets/videos/
     * @param type      type de couche (BACKGROUND ou FOREGROUND)
     * @param loop      si vrai, la vidéo boucle indéfiniment
     */
    public VideoLayer(StackPane parent, String videoName, Type type, boolean loop) {
        this.parent = parent;
        this.videoName = videoName;
        this.type = type;

        String key = normalizeName(videoName);
        preloadVideo(videoName); // Préchargement async

        // Récupérer le MediaPlayer du cache
        synchronized (playerCache) {
            if (playerCache.containsKey(key)) {
                CachedPlayer cp = playerCache.get(key);
                cp.increment();
                this.player = cp.player;
            } else {
                Media media = mediaCache.computeIfAbsent(key, k -> loadMedia(videoName));
                MediaPlayer mp = new MediaPlayer(media);
                playerCache.put(key, new CachedPlayer(mp));
                this.player = mp;
            }
        }

        // Paramètres du player
        player.setCycleCount(loop ? MediaPlayer.INDEFINITE : 1);
        player.setMute(type == Type.BACKGROUND);

        // Création de la MediaView
        this.view = new MediaView(player);
        view.setPreserveRatio(true);
        //view.fitWidthProperty().bind(parent.widthProperty());
        //view.fitHeightProperty().bind(parent.heightProperty());
        view.setFitWidth(1920);
        view.setFitHeight(1080);
        view.setOpacity(0);

        // Ajout au parent sur le thread FX
        Platform.runLater(() -> {
            if (type == Type.BACKGROUND) parent.getChildren().add(0, view);
            else parent.getChildren().add(view);
        });

        // Lecture lorsque prêt
        player.setOnReady(() -> {
            player.seek(player.getStartTime());
            player.play();
            fadeIn();
        });
    }

    /**
     * Normalise un nom de vidéo pour utilisation dans les caches (minuscules, trim).
     *
     * @param name nom brut
     * @return version normalisée
     */
    private static String normalizeName(String name) { return name.toLowerCase().trim(); }

    /**
     * Précharge une vidéo de manière asynchrone pour garantir une lecture fluide au moment de l'utilisation.
     * Si le Media ou le MediaPlayer sont déjà en cache, aucun chargement n'est effectué.
     *
     * @param videoName nom du fichier vidéo
     */
    public static void preloadVideo(String videoName) {
        String key = normalizeName(videoName);
        if (mediaCache.containsKey(key) && playerCache.containsKey(key)) return;

        preloadExecutor.submit(() -> {
            try {
                Media media = mediaCache.computeIfAbsent(key, k -> loadMedia(videoName));
                synchronized (playerCache) {
                    playerCache.computeIfAbsent(key, k -> {
                        MediaPlayer mp = new MediaPlayer(media);
                        mp.setCycleCount(MediaPlayer.INDEFINITE);
                        mp.setMute(true);
                        mp.setOnReady(mp::pause); // Prépare la vidéo pour lecture fluide
                        System.out.println("[VideoLayer] Préchargée : " + videoName);
                        return new CachedPlayer(mp);
                    });
                }
            } catch (Exception e) {
                System.err.println("[VideoLayer] Erreur preload vidéo : " + videoName);
                e.printStackTrace();
            }
        });
    }

    /**
     * Version asynchrone renvoyant un {@link CompletableFuture} contenant le MediaPlayer préchargé.
     *
     * @param videoName nom du fichier vidéo
     * @return future résolu avec un MediaPlayer initialisé et prêt à lire
     */
    public static CompletableFuture<MediaPlayer> preloadVideoAsync(String videoName) {
        String key = normalizeName(videoName);
        return CompletableFuture.supplyAsync(() -> {
            try {
                Media media = mediaCache.computeIfAbsent(key, k -> loadMedia(videoName));
                synchronized (playerCache) {
                    CachedPlayer cp = playerCache.get(key);
                    if (cp != null) {
                        cp.increment();
                        return cp.player;
                    } else {
                        MediaPlayer mp = new MediaPlayer(media);
                        mp.setCycleCount(MediaPlayer.INDEFINITE);
                        mp.setMute(true);
                        mp.setOnReady(mp::pause); // prépare le flux pour lecture fluide
                        cp = new CachedPlayer(mp);
                        playerCache.put(key, cp);
                        return mp;
                    }
                }
            } catch (Exception e) {
                throw new RuntimeException("Erreur preload vidéo : " + videoName, e);
            }
        }, preloadExecutor);
    }

    /**
     * Charge un fichier vidéo depuis le dossier "/assets/videos/".
     *
     * @param videoName nom du fichier vidéo
     * @return Media chargé
     */
    private static Media loadMedia(String videoName) {
        try {
            var resource = VideoLayer.class.getResource("/assets/videos/" + videoName);
            if (resource == null) throw new RuntimeException("Fichier vidéo introuvable : " + videoName);
            return new Media(resource.toExternalForm());
        } catch (Exception e) {
            throw new RuntimeException("Erreur chargement Media : " + videoName, e);
        }
    }

    /**
     * Applique une transition fade-in sur la vidéo.
     */
    public void fadeIn() {
        Platform.runLater(() -> {
            FadeTransition ft = new FadeTransition(Duration.millis(600), view);
            ft.setFromValue(0);
            ft.setToValue(1);
            ft.play();
        });
    }

    /**
     * Applique un fade-out puis exécute un callback une fois terminé.
     * @param onFinished action exécutée lorsque le fade-out se termine
     */
    public void fadeOut(Runnable onFinished) {
        Platform.runLater(() -> {
            FadeTransition ft = new FadeTransition(Duration.millis(600), view);
            ft.setFromValue(view.getOpacity());
            ft.setToValue(0);
            ft.setOnFinished(e -> onFinished.run());
            ft.play();
        });
    }

    /** Relance immédiatement la lecture de la vidéo depuis le début avec un fade-in. */
    public void play() {
        Platform.runLater(() -> {
            player.seek(player.getStartTime());
            fadeIn();
            player.play();
        });
    }

    /** Stoppe proprement la vidéo après un fade-out. */
    public void stop() {
        fadeOut(() -> Platform.runLater(player::stop));
    }

    /**
     * Supprime la vidéo du parent, décrémente son compteur de référence,
     * et détruit le MediaPlayer si plus aucune instance ne l'utilise.
     */
    public void dispose() {
        removeFromParent();
        String key = normalizeName(videoName);

        synchronized (playerCache) {
            CachedPlayer cp = playerCache.get(key);
            if (cp != null && cp.decrement() <= 0) {
                cp.player.dispose();
                playerCache.remove(key);
            }
        }
    }

    /** Retire visuellement cette VideoLayer du conteneur parent. */
    public void removeFromParent() {
        if (view != null && parent != null) Platform.runLater(() -> parent.getChildren().remove(view));
    }

    /** @return le MediaPlayer associé à cette couche vidéo */
    public MediaPlayer getPlayer() { return player; }

    /** @return la MediaView affichée dans le parent */
    public MediaView getView() { return view; }
}
