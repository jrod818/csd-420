/*
 * Author: Jose Rodriguez
 * Date: November 29, 2026
 * Course: CSD420 | Assignment: Module 7.2
 * Description: Verify circle count, CSS fill, stroke, and IDs.
 */
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class RodriguezModule7Test extends Application {
    /** Applies CSS and verifies the actual rendered style properties. */
    @Override
    public void start(Stage stage) {
        try {
            Scene scene = RodriguezModule7.createScene();
            stage.setScene(scene);
            HBox root = (HBox) scene.getRoot();
            root.applyCss();
            check(root.getChildren().size() == 4, "Four circles");
            Color[] expected = {Color.WHITE, Color.WHITE, Color.RED, Color.GREEN};
            for (int i = 0; i < 4; i++) {
                Circle c = (Circle) root.getChildren().get(i);
                check(expected[i].equals(c.getFill()), "Circle " + (i + 1) + " fill");
                check(Color.BLACK.equals(c.getStroke()), "Circle " + (i + 1) + " stroke");
                check(c.getStyleClass().contains("plaincircle"), "Circle " + (i + 1) + " style class");
            }
            check(scene.lookup("#redcircle") == root.getChildren().get(2), "Red ID");
            check(scene.lookup("#greencircle") == root.getChildren().get(3), "Green ID");
            System.out.println("All 15 tests passed.");
        } finally {
            Platform.exit();
        }
    }

    /** Reports a passing test or throws an error when a check fails. */
    private static void check(boolean condition, String description) {
        if (!condition) throw new AssertionError("FAIL: " + description);
        System.out.println("PASS: " + description);
    }

    /** Launches the test on the JavaFX application thread. */
    public static void main(String[] args) {
        launch(args);
    }
}
