package app;

// JavaFX
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

// DB
import repository.DatabaseInitializer;

public class Main extends Application {

    // Start
    @Override
    public void start(Stage stage) {
        // DB Initializer
        DatabaseInitializer.initialize();

        // Java FX Settings
        Label label = new Label("Hello, Galmulinu!");
        Scene scene = new Scene(label, 400, 200);
        stage.setTitle("Galmulinu");
        stage.setScene(scene);
        stage.show();
    }

    // Main
    public static void main(String[] args) {
        launch(args);
    }
}