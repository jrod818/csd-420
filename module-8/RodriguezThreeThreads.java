/*
 * Author: Jose Rodriguez
 * Date: November 29, 2026
 * Course: CSD420 - Advanced Java Programming
 * Assignment: Module 8.2 Programming Assignment
 * Description: Uses three concurrent threads to generate random letters,
 * digits, and special characters in a JavaFX text area.
 */

import java.util.concurrent.ThreadLocalRandom;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class RodriguezThreeThreads extends Application {
    private static final int COUNT = 10000;
    private static final String LETTERS = "abcdefghijklmnopqrstuvwxyz";
    private static final String DIGITS = "0123456789";
    private static final String SYMBOLS = "!@#$%&*^";
    private final int[] totals = new int[3];
    private TextArea output;
    private Label status;

    /** Creates the interface and starts three independent worker threads. */
    @Override
    public void start(Stage stage) {
        output = new TextArea();
        output.setEditable(false);
        output.setWrapText(true);
        status = new Label("Generating characters...");
        BorderPane root = new BorderPane(output);
        root.setBottom(status);
        stage.setTitle("Rodriguez - Three Threads");
        stage.setScene(new Scene(root, 800, 500));
        stage.show();

        startWorker(LETTERS, 0, "Letters");
        startWorker(DIGITS, 1, "Digits");
        startWorker(SYMBOLS, 2, "Symbols");
    }

    /**
     * Starts a thread that generates one random character at a time.
     * @param characters permitted characters for this worker
     * @param index index of the worker's character counter
     * @param name descriptive thread name
     */
    private void startWorker(String characters, int index, String name) {
        Runnable task = () -> {
            for (int i = 0; i < COUNT; i++) {
                char character = characters.charAt(
                        ThreadLocalRandom.current().nextInt(characters.length()));
                // Only the JavaFX application thread may update the interface.
                Platform.runLater(() -> appendCharacter(character, index));
                // Briefly yield periodically to encourage interleaving.
                if (i % 20 == 0) {
                    try {
                        Thread.sleep(1);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
            }
        };
        Thread worker = new Thread(task, name);
        worker.setDaemon(true);
        worker.start();
    }

    /** Appends one character and verifies the output when all tasks finish.
     * @param character generated character
     * @param index worker counter index
     */
    private void appendCharacter(char character, int index) {
        output.appendText(String.valueOf(character));
        totals[index]++;
        if (totals[0] + totals[1] + totals[2] == 3 * COUNT) {
            verifyOutput();
        }
    }

    /** Counts the actual displayed characters and reports the test result. */
    private void verifyOutput() {
        int letters = 0, digits = 0, symbols = 0;
        String text = output.getText();
        for (char c : text.toCharArray()) {
            if (LETTERS.indexOf(c) >= 0) letters++;
            else if (DIGITS.indexOf(c) >= 0) digits++;
            else if (SYMBOLS.indexOf(c) >= 0) symbols++;
        }
        boolean passed = letters == COUNT && digits == COUNT
                && symbols == COUNT && text.length() == 3 * COUNT;
        String result = "Letters: " + letters + " | Digits: " + digits
                + " | Symbols: " + symbols + " | Total: " + text.length()
                + " | Test: " + (passed ? "PASS" : "FAIL");
        status.setText(result);
        System.out.println(result);
    }

    /** Launches the JavaFX application. @param args command-line arguments */
    public static void main(String[] args) {
        launch(args);
    }
}
