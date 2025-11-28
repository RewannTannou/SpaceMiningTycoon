package screens;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import ui.VideoLayer;

/**
 * Représente l’écran de sélection de vaisseau.
 * <p>
 * Cet écran permet au joueur de choisir le type de vaisseau pour commencer une partie :
 * <ul>
 *     <li>Vaisseau rapide</li>
 *     <li>Transporteur standard</li>
 *     <li>Vaisseau discount</li>
 * </ul>
 * <p>
 * Il précharge également plusieurs vidéos de jeu pour une expérience fluide lors
 * du démarrage de la partie.
 */
public class ShipSelectionScene {

    /** Scène JavaFX représentant l’écran de sélection. */
    private final Scene scene;

    /** Conteneur racine pour la scène. */
    private final StackPane root;

    /**
     * Construit l’écran de sélection de vaisseau.
     * <p>
     * Cette méthode :
     * <ul>
     *     <li>crée les boutons de sélection pour chaque type de vaisseau</li>
     *     <li>associe chaque bouton à la méthode de démarrage de jeu correspondante</li>
     *     <li>ajoute un arrière-plan vidéo via {@link VideoLayer}</li>
     *     <li>précharge plusieurs vidéos pour une lecture fluide</li>
     *     <li>configure la scène pour le plein écran</li>
     * </ul>
     *
     * @param stage la fenêtre principale du jeu
     */
    public ShipSelectionScene(Stage stage) {

        Button speedBtn = new Button("Vaisseau Rapide");
        Button stockBtn = new Button("Transporteur");
        Button discountBtn = new Button("Discount");

        speedBtn.setOnAction(e -> startGame(stage, "speed", false));
        stockBtn.setOnAction(e -> startGame(stage, "stock", false));
        discountBtn.setOnAction(e -> startGame(stage, "discount", false));

        VBox menuBox = new VBox(20, speedBtn, stockBtn, discountBtn);
        menuBox.setAlignment(Pos.CENTER);
        menuBox.setStyle("-fx-background-color: rgba(0, 0, 0, 0.5); -fx-padding: 50; -fx-background-radius: 10;");

        root = new StackPane();
        //new VideoBackground(root, "video_menu.mp4");
        VideoLayer menuVideo = new VideoLayer(root, "video_menu_comp.mp4", VideoLayer.Type.BACKGROUND, true);
        menuVideo.play();

        root.getChildren().add(menuBox);
        StackPane.setAlignment(menuBox, Pos.CENTER);

        scene = new Scene(root, 1920, 1080);
        stage.setScene(scene);
        stage.setFullScreen(true);
        stage.setFullScreenExitHint("");
        stage.show();

        VideoLayer.preloadVideo("Mercatora_comp.mp4");
        VideoLayer.preloadVideo("Aurea_comp.mp4");
        VideoLayer.preloadVideo("Crysalon_comp.mp4");
        VideoLayer.preloadVideo("Orichara_comp.mp4");
        VideoLayer.preloadVideo("travel_comp.mp4");
    }

    /**
     * Démarre une partie avec le vaisseau sélectionné.
     * <p>
     * Remplace la scène actuelle par celle du jeu.
     *
     * @param stage    fenêtre principale
     * @param type     type de vaisseau sélectionné ("speed", "stock", "discount")
     * @param loadGame true si une partie sauvegardée doit être chargée
     */
    public static void startGame(Stage stage, String type,boolean loadGame) {
        GameScene game = new GameScene(stage, type, loadGame);
        stage.setScene(game.getScene());
        stage.setFullScreenExitHint("");
        stage.setFullScreenExitKeyCombination(null);
        stage.setFullScreen(true);
    }

    /** @return la scène JavaFX représentant l’écran de sélection de vaisseau */
    public Scene getScene() {
        return scene;
    }

    /** @return le conteneur racine de la scène */
    public StackPane getRootPane() {
        return root;
    }
}
