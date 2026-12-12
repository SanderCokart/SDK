import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class HelloJavaFX extends Application {
    @Override
    public void start(Stage stage) {
        Label label = new Label("Hello JavaFX from the local SDK example!");
        label.setStyle("-fx-font-size: 20px;");
        stage.setTitle("SDK Example");
        stage.setScene(new Scene(new StackPane(label), 480, 120));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
