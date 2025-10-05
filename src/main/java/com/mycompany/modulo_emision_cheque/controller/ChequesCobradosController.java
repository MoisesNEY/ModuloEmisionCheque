package com.mycompany.modulo_emision_cheque.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class ChequesCobradosController {

    // Componentes de la interfaz de usuario inyectados desde FXML
    @FXML
    private ComboBox<String> chequesPorComboBox;

    @FXML
    private Label totalRegistrosLabel;

    @FXML
    private TableView<?> chequesCobradosTableView; // Usar TableView<?> si el tipo de dato aún no está definido
    @FXML
    private TableColumn<?, ?> chequeNroColumn; // Usar TableColumn<?, ?> si el tipo de dato aún no está definido
    @FXML
    private TableColumn<?, ?> emitidoColumn;
    @FXML
    private TableColumn<?, ?> pagadoAColumn;
    @FXML
    private TableColumn<?, ?> referenciaColumn;
    @FXML
    private TableColumn<?, ?> montoUSDColumn;
    @FXML
    private TableColumn<?, ?> situacionColumn;
    @FXML
    private TableColumn<?, ?> cobradoColumn; // Podría ser TableColumn<TuObjeto, Boolean> si es un CheckBox

    @FXML
    private Button aceptarButton;
    @FXML
    private Button imprimirButton;
    @FXML
    private Button salirButton;

    /**
     * Constructor del controlador.
     */
    public ChequesCobradosController() {
    }

    /**
     * Este método se llama automáticamente después de que el FXML ha sido completamente cargado
     * y todos los elementos @FXML han sido inyectados.
     */
    @FXML
    private void initialize() {
    }

    // Métodos para manejar las acciones de los botones (onAction)
    
    @FXML
    private void handleAceptar() {
        System.out.println("Botón Aceptar presionado");
    }

    @FXML
    private void handleImprimir() {
        System.out.println("Botón Imprimir presionado");
    }

    @FXML
    private void handleSalir() {
        System.out.println("Botón Salir presionado");
    }

}