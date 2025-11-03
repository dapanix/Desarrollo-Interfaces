package org.example.pruebajavafx;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class SumaController implements Initializable {

    @FXML
    private Button botonSumar;
    @FXML
    private TextField TextField1;
    @FXML
    private TextField TextField2;
    @FXML
    private TextField TextfieldResultado;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
    }

    @FXML
    private void sumar(ActionEvent event) {
        try {
            int op1 = Integer.parseInt(TextField1.getText());
            int op2 = Integer.parseInt(TextField2.getText());

            int resultado = op1 + op2;
            TextfieldResultado.setText(String.valueOf(resultado));
        } catch (Exception e) {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Error");
            alerta.setHeaderText(null);
            alerta.setContentText("Formato incorrecto. Introduce solo números.");
            alerta.showAndWait();
        }
    }
}
