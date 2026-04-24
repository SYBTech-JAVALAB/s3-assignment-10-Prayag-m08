import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class SimpleArithmeticApp extends Application {

    @Override
    public void start(Stage stage) {
        // Input fields
        TextField num1Field = new TextField();
        num1Field.setPromptText("Number 1");
        TextField num2Field = new TextField();
        num2Field.setPromptText("Number 2");

        // Result field
        TextField resultField = new TextField();
        resultField.setEditable(false);
        resultField.setPromptText("Result");

        // Buttons
        Button addBtn = new Button("+");
        Button subBtn = new Button("-");
        Button mulBtn = new Button("*");
        Button divBtn = new Button("/");

        // Event handling
        addBtn.setOnAction(e -> {
            try {
                int a = Integer.parseInt(num1Field.getText());
                int b = Integer.parseInt(num2Field.getText());
                resultField.setText(String.valueOf(a + b));
            } catch (Exception ex) {
                resultField.setText("Invalid input");
            }
        });

        subBtn.setOnAction(e -> {
            try {
                int a = Integer.parseInt(num1Field.getText());
                int b = Integer.parseInt(num2Field.getText());
                resultField.setText(String.valueOf(a - b));
            } catch (Exception ex) {
                resultField.setText("Invalid input");
            }
        });

        mulBtn.setOnAction(e -> {
            try {
                int a = Integer.parseInt(num1Field.getText());
                int b = Integer.parseInt(num2Field.getText());
                resultField.setText(String.valueOf(a * b));
            } catch (Exception ex) {
                resultField.setText("Invalid input");
            }
        });

        divBtn.setOnAction(e -> {
            try {
                int a = Integer.parseInt(num1Field.getText());
                int b = Integer.parseInt(num2Field.getText());
                if (b == 0) {
                    resultField.setText("Division by zero!");
                } else {
                    resultField.setText(String.valueOf(a / b));
                }
            } catch (Exception ex) {
                resultField.setText("Invalid input");
            }
        });

        // Layout
        VBox root = new VBox(10, num1Field, num2Field, addBtn, subBtn, mulBtn, divBtn, resultField);

        // Scene setup
        stage.setScene(new Scene(root, 250, 300));
        stage.setTitle("Simple Arithmetic");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
