/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.modulo_emision_cheque.controller;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

/**
 *
 * @author Hp
 */

public class MainLayoutController implements Initializable {

    @FXML
    private StackPane contentPane;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Carga la vista de Chequera por defecto al iniciar la aplicación
        loadContentView("/fxml/ChequeraView.fxml");
    }

    @FXML
    private void handleVerChequera() {
        loadContentView("/fxml/ChequeraView.fxml");
    }

    @FXML
    private void handleVerDepositosRetiros() {
        loadContentView("/fxml/DepositosRetiros.fxml");
    }

    @FXML
    private void handleRealizarConsulta() {
        loadContentView("/fxml/ConsultasView.fxml");
    }
    @FXML
    private void handleVerChequesCobrados() {
        loadContentView("/fxml/ChequesCobradosView.fxml");
    }
    @FXML
    private void handleConfiguracion() {
        loadContentView("/fxml/VariosView.fxml");
    }
    

    private void loadContentView(String fxmlPath) {
        try {
            contentPane.getChildren().clear();
            Parent contentView = FXMLLoader.load(getClass().getResource(fxmlPath));
            contentPane.getChildren().add(contentView);
        } catch (IOException e) {
            System.err.println("Error al cargar la vista de contenido: " + fxmlPath);
            e.printStackTrace();
        }
    }
}
