package programmercalc.mycalculator;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    private TextField display;

    @FXML
    private Label binLabel;

    @FXML
    private Label decLabel;

    @FXML
    private Label hexLabel;

    @FXML
    private Label octLabel;

    private int firstValue = 0;
    private String operator = "";
    private boolean waitingForSecond = false;

    // Handles number buttons (0–9)
    @FXML
    void handleNumber(ActionEvent event) {
        Button btn = (Button) event.getSource();

        if (waitingForSecond) {
            display.clear();
            waitingForSecond = false;
        }

        display.setText(display.getText() + btn.getText());
        updateConversions();
    }

    // Handles AND, OR, XOR, <<, >>
    @FXML
    void handleOperator(ActionEvent event) {
        Button btn = (Button) event.getSource();

        if (!display.getText().isEmpty()) {
            firstValue = Integer.parseInt(display.getText()); // decimal input
            operator = btn.getText();
            waitingForSecond = true;
        }
    }

    // Handles =
    @FXML
    void handleEquals() {
        if (display.getText().isEmpty()) return;

        int secondValue = Integer.parseInt(display.getText());
        int result = 0;

        switch (operator) {
            case "AND":
                result = firstValue & secondValue;
                break;
            case "OR":
                result = firstValue | secondValue;
                break;
            case "XOR":
                result = firstValue ^ secondValue;
                break;
            case "<<":
                result = firstValue << secondValue;
                break;
            case ">>":
                result = firstValue >> secondValue;
                break;
        }

        display.setText(String.valueOf(result));
        updateConversions();
    }

    // Clears everything
    @FXML
    void handleClear() {
        display.clear();
        binLabel.setText("0");
        decLabel.setText("0");
        hexLabel.setText("0");
        octLabel.setText("0");
        firstValue = 0;
        operator = "";
    }

    // Updates BIN / DEC / HEX / OCT
    private void updateConversions() {
        if (display.getText().isEmpty()) return;

        int value = Integer.parseInt(display.getText());

        decLabel.setText(String.valueOf(value));
        binLabel.setText(Integer.toBinaryString(value));
        hexLabel.setText(Integer.toHexString(value).toUpperCase());
        octLabel.setText(Integer.toOctalString(value));
    }
}
