module programmercalc.mycalculator {
    requires javafx.controls;
    requires javafx.fxml;


    opens programmercalc.mycalculator to javafx.fxml;
    exports programmercalc.mycalculator;
}