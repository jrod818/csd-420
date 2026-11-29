/*
 * Author: Jose Rodriguez
 * Date: November 29, 2026
 * Course: CSD420
 * Assignment: Module 7.2
 * Description: Display four circles styled using an external CSS file.
 */
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.shape.Circle;
import javafx.geometry.Pos;
import javafx.stage.Stage;

public class RodriguezModule7 extends Application {
    /** Creates the four circles and loads the external stylesheet. */
    public static Scene createScene() {
        HBox root = new HBox(15);
        root.setAlignment(Pos.CENTER);
        for (int i = 0; i < 4; i++) {
            Circle circle = new Circle(35);
            circle.getStyleClass().add("plaincircle");
            if (i == 2) circle.setId("redcircle");
            if (i == 3) circle.setId("greencircle");
            root.getChildren().add(circle);
        }
        Scene scene = new Scene(root, 380, 140);
        scene.getStylesheets().add(RodriguezModule7.class
            .getResource("mystyle.css").toExternalForm());
        return scene;
    }

    /** Displays the styled circles in the application window. */
    @Override
    public void start(Stage stage) {
        stage.setTitle("Module 7 - CSS Circles");
        stage.setScene(createScene());
        stage.show();
    }

    /** Launches JavaFX. */
    public static void main(String[] args) {
        launch(args);
    }
}
