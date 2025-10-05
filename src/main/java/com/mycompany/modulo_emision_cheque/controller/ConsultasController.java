package com.mycompany.modulo_emision_cheque.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;

public class ConsultasController {

    // Componentes de la interfaz de usuario inyectados desde FXML
    @FXML
    private ComboBox<String> buscarComboBox; // Asumiendo que contendrá Strings, ajusta si es necesario
    @FXML
    private RadioButton porPeriodoRadioButton;
    @FXML
    private TextField diasTextField;
    @FXML
    private RadioButton porRangoRadioButton;
    @FXML
    private DatePicker fechaDesdeDatePicker;
    @FXML
    private DatePicker fechaHastaDatePicker;

    // pero si lo necesitas en el controlador para manejar su valor, lo puedes inyectar)
    @FXML
    private ToggleGroup filtroTipoToggleGroup; 
    
    @FXML
    private TableView<?> consultasTableView; // Usar TableView<?> si el tipo de dato aún no está definido
    @FXML
    private TableColumn<?, ?> emisionColumn; // Usar TableColumn<?, ?> si el tipo de dato aún no está definido
    @FXML
    private TableColumn<?, ?> tipoColumn;
    @FXML
    private TableColumn<?, ?> descripcionColumn;
    @FXML
    private TableColumn<?, ?> retirosColumn;
    @FXML
    private TableColumn<?, ?> depositosColumn;
    @FXML
    private TableColumn<?, ?> balanceColumn;

    @FXML
    private Label totalRegistrosLabel;

    @FXML
    private Button mostrarButton;
    @FXML
    private Button imprimirButton;
    @FXML
    private Button salirButton;

    /**
     * Constructor del controlador (opcional, pero puede ser útil para inicializaciones).
     */
    public ConsultasController() {
        // Inicializaciones si son necesarias antes de que los @FXML sean inyectados
    }

    /**
     * Este método se llama automáticamente después de que el FXML haya sido completamente cargado
     * y todos los elementos @FXML hayan sido inyectados.
     */
    @FXML
    private void initialize() {
    }

    // Métodos para manejar las acciones de los botones (onAction)
    
    @FXML
    private void handleMostrar() {
        System.out.println("Botón Mostrar presionado");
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