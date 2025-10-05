package com.mycompany.modulo_emision_cheque.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;

public class DepositosRetirosController {

    // Aquí van tus elementos FXML de la ventana principal
    @FXML
    private Label totalRegistrosLabel;
    @FXML
    private TableView<?> tableView;
    @FXML
    private TableColumn<?, ?> nroTransaccionColumn;
    @FXML
    private TableColumn<?, ?> fechaColumn;
    @FXML
    private TableColumn<?, ?> tipoColumn;
    @FXML
    private TableColumn<?, ?> referenciaColumn;
    @FXML
    private TableColumn<?, ?> montoUsdColumn;
    @FXML
    private Button nuevoButton;

    @FXML
    public void initialize() {
        System.out.println("Controlador DepositosRetirosController inicializado.");
    }

    @FXML
    private void handleNuevo(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/NuevoDepositoRetiro.fxml"));
            Parent root = loader.load();

            NuevoDepositoRetiroController nuevoController = loader.getController();
            // nuevoController.initData(algunaData); // Un método que podrías crear en NuevoDepositoRetiroController

            Stage dialogStage = new Stage();
            dialogStage.setTitle("Nuevo Depósito / Retiro"); // Título de la ventana emergente
            dialogStage.initModality(Modality.WINDOW_MODAL); 
            
            dialogStage.initOwner(((javafx.scene.Node) event.getSource()).getScene().getWindow());

            Scene scene = new Scene(root);
            dialogStage.setScene(scene);
            dialogStage.showAndWait(); // Muestra el diálogo y espera hasta que se cierre

            System.out.println("Ventana de nuevo depósito/retiro cerrada.");

        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Error al cargar la ventana de nuevo depósito/retiro: " + e.getMessage());
        }
    }

    @FXML
    private void handleModificar(ActionEvent event) {
        System.out.println("Botón Modificar presionado.");
    }

    @FXML
    private void handleEliminar(ActionEvent event) {
        System.out.println("Botón Eliminar presionado.");
    }

    @FXML
    private void handleImprimir(ActionEvent event) {
        System.out.println("Botón Imprimir presionado.");
    }

    @FXML
    private void handleSalir(ActionEvent event) {
        System.out.println("Botón Salir presionado.");
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

    // Método de ejemplo para cargar datos en la tabla (deberás implementarlo)
    private void loadTransactions() {
    }
}