package screens;

import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Screen;
import javafx.stage.Stage;
import ui.VideoLayer;

/**
 * Représente l’écran principal du menu du jeu.
 * <p>
 * Cet écran constitue le point d’entrée de l’application et propose
 * les actions principales disponibles pour le joueur :
 * <ul>
 *     <li>Démarrer une nouvelle partie</li>
 *     <li>Charger une sauvegarde</li>
 *     <li>Accéder aux options</li>
 *     <li>Quitter le jeu</li>
 * </ul>
 *
 * L’écran utilise une vidéo en arrière-plan via {@link VideoLayer} afin
 * de créer une ambiance visuelle immersive.
 */
public class MainMenuScene {

    /** Scène JavaFX affichant le menu principal. */
    private final Scene scene;

    /** Conteneur principal de l’interface. */
    private final StackPane root;

    /**
     * Construit et initialise la scène du menu principal.
     * <p>
     * Cette méthode :
     * <ul>
     *     <li>crée le menu et ses boutons</li>
     *     <li>associe les actions de navigation aux différents boutons</li>
     *     <li>installe une vidéo d’arrière-plan</li>
     *     <li>configure la scène pour s’adapter à la résolution de l’écran</li>
     *     <li>active le mode plein écran</li>
     * </ul>
     *
     * @param stage la fenêtre principale dans laquelle afficher le menu
     */
    public MainMenuScene(Stage stage) {

        Button newGameBtn = new Button("Nouvelle Partie");
        Button loadBtn = new Button("Charger Partie");
        Button settingsBtn = new Button("Options");
        Button quitBtn = new Button("Quitter");

        newGameBtn.setOnAction(e -> {
            ShipSelectionScene select = new ShipSelectionScene(stage);
            stage.setScene(select.getScene());
        });

        loadBtn.setOnAction(e -> {
            ShipSelectionScene.startGame(stage, "load", true);
        });

        settingsBtn.setOnAction(e -> {
            SettingsScene settings = new SettingsScene(stage);
            stage.setScene(settings.getScene());
        });

        quitBtn.setOnAction(e -> stage.close());

        VBox menuBox = new VBox(25, newGameBtn, loadBtn, settingsBtn, quitBtn);
        menuBox.setAlignment(Pos.CENTER);
        menuBox.setStyle(
                "-fx-background-color: rgba(0, 0, 0, 0.5); " + "-fx-padding: 50; " + "-fx-background-radius: 10;"
        );

        root = new StackPane();
        VideoLayer menuVideo = new VideoLayer(root, "video_menu_comp.mp4", VideoLayer.Type.BACKGROUND, true);
        menuVideo.play();

        root.getChildren().add(menuBox);
        StackPane.setAlignment(menuBox, Pos.CENTER);

        Rectangle2D screenBounds = Screen.getPrimary().getBounds();
        scene = new Scene(root, screenBounds.getWidth(), screenBounds.getHeight());

        stage.setScene(scene);
        stage.setFullScreen(true);
        stage.setFullScreenExitHint("");
        stage.show();
    }

    /** @return la scène JavaFX représentant le menu principal. */
    public Scene getScene() {
        return scene;
    }

    /** @return le conteneur racine utilisé par la scène. */
    public StackPane getRootPane() {
        return root;
    }
}
