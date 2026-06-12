module br.com.ginaldo {
    requires javafx.controls;
    requires javafx.fxml;

    opens br.com.ginaldo to javafx.fxml;
    exports br.com.ginaldo;
}
