import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import screens.MainMenuScene;
import ui.VideoLayer;
import javafx.application.Platform;


/**
 * Classe principale de l'application Space Mining.
 * <p>
 * Cette classe hérite de {@link Application} et sert de point d'entrée
 * pour le jeu. Elle initialise la scène principale, le menu, le fond vidéo,
 * et configure le plein écran et les touches de raccourci.
 */
public class Main extends Application {

    /**
     * Point d'entrée JavaFX de l'application.
     * Initialise le menu principal avec fond vidéo et configure la scène.
     *
     * @param stage la fenêtre principale de l'application
     */
    @Override
    public void start(Stage stage) {
        StackPane root = new StackPane();

        //new VideoBackground(root, "video_menu.mp4");
        VideoLayer.preloadVideoAsync("video_menu_comp.mp4").thenAccept(player -> {
            Platform.runLater(() -> {
                VideoLayer menuVideo = new VideoLayer(root, "video_menu_comp.mp4", VideoLayer.Type.BACKGROUND, true);
                menuVideo.play();
            });
        });


        MainMenuScene menu = new MainMenuScene(stage);
        root.getChildren().add(menu.getRootPane());

        Scene scene = new Scene(root, 1920, 1080);

        stage.setFullScreenExitHint("");
        stage.setFullScreenExitKeyCombination(null);

        scene.setOnKeyPressed(e -> {
            switch (e.getCode()) {
                case F11 -> stage.setFullScreen(!stage.isFullScreen());
            }
        });

        stage.setScene(scene);
        stage.setTitle("Space Mining - Menu");
        stage.setFullScreen(true);
        stage.show();
    }

    /**
     * Méthode principale Java standard pour lancer l'application.
     *
     * @param args arguments de la ligne de commande
     */
    public static void main(String[] args) {
        launch(args);
    }
}
