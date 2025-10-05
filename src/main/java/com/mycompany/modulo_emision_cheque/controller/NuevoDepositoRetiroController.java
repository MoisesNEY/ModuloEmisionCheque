package com.mycompany.modulo_emision_cheque.controller;

import java.time.LocalDate;
import javafx.collections.FXCollections; // ¡Necesitas esta importación!
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class NuevoDepositoRetiroController {

    @FXML
    private Label nroTransaccionLabel;
    @FXML
    private ComboBox<String> tipoOperacionComboBox;
    @FXML
    private TextField montoTextField;
    @FXML
    private DatePicker fechaEmisionDatePicker;
    @FXML
    private TextField montoEnLetrasTextField;
    @FXML
    private TextField referenciaTextField;
    @FXML
    private TextField balanceTextField;

    // Método que se llama automáticamente después de que el FXML ha sido cargado
    @FXML
    public void initialize() {
        // Establecer un número de transacción inicial de ejemplo
        nroTransaccionLabel.setText("1001");

        // Poblar el ComboBox de tipoOperacion aquí en el controlador
        tipoOperacionComboBox.setItems(FXCollections.observableArrayList("DEPOSITO", "RETIRO"));
        tipoOperacionComboBox.getSelectionModel().selectFirst(); // Opcional: selecciona el primer elemento por defecto

        fechaEmisionDatePicker.setValue(LocalDate.now());

    }

    @FXML
    private void handleAceptar(ActionEvent event) {
        String tipo = tipoOperacionComboBox.getValue();
        String monto = montoTextField.getText();
        // ... obtener los demás valores y procesarlos

        System.out.println("Transacción guardada: " + tipo + " - " + monto);

        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

    @FXML
    private void handleCancelar(ActionEvent event) {
        System.out.println("Operación cancelada.");

        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
}