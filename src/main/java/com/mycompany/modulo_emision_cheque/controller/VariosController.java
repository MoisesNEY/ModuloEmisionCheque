package com.mycompany.modulo_emision_cheque.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
public class VariosController {

    // Tabla de Cuentas Corrientes
    @FXML
    private TableView<?> cuentasCorrientesTableView; // Reemplaza '?' con el tipo de objeto de tu modelo de cuenta
    @FXML
    private TableColumn<?, ?> nroCtaCteColumn;
    @FXML
    private TableColumn<?, ?> bancoColumn;
    @FXML
    private TableColumn<?, ?> paraUsoDeColumn;
    @FXML
    private TableColumn<?, ?> sgteNroChequeColumn;
    @FXML
    private TableColumn<?, ?> saldoUSDColumn;

    // Botones de Gestión de Cuentas
    @FXML
    private Button crearCtaButton;
    @FXML
    private Button modificarButton;
    @FXML
    private Button eliminarButton;
    @FXML
    private Button consultaButton;

    // Botones de Informes/Funciones Adicionales
    @FXML
    private Button estadoCuentaButton;
    @FXML
    private Button reconciliacionButton;
    @FXML
    private Button depositosRetirosButton;
    @FXML
    private Button dctosCxPButton;
    @FXML
    private Button comparativoButton;
    @FXML
    private Button chequesXEmprButton;
    @FXML
    private Button chequesXCategoButton;
    @FXML
    private Button categoriasButton;
    @FXML
    private Button docsCxCButton; // Nuevo botón
    @FXML
    private Button graficosCtaCteButton; // Nuevo botón

    // Botones de la columna lateral derecha
    @FXML
    private Button categoriasSideButton;
    @FXML
    private Button beneficiariosSideButton;
    @FXML
    private Button salirButton;

    /**
     * Constructor del controlador.
     */
    public VariosController() {
        // Inicializaciones del constructor si son necesarias
    }

    /**
     * Este método se llama automáticamente después de que el FXML ha sido completamente cargado
     * y todos los elementos @FXML han sido inyectados.
     */
    @FXML
    private void initialize() {
    }


    
    // Gestión de Cuentas
    @FXML
    private void handleCrearCta() {
        System.out.println("Botón Crear Cta. presionado");
    }

    @FXML
    private void handleModificarCta() {
        System.out.println("Botón Modificar Cta. presionado");
    }

    @FXML
    private void handleEliminarCta() {
        System.out.println("Botón Eliminar Cta. presionado");
    }

    @FXML
    private void handleConsultaCta() {
        System.out.println("Botón Consulta Cta. presionado");
    }

    // Informes/Funciones Adicionales
    @FXML
    private void handleEstadoCuenta() {
        System.out.println("Botón Estado de Cuenta presionado");
    }

    @FXML
    private void handleReconciliacion() {
        System.out.println("Botón Reconciliación presionado");
    }

    @FXML
    private void handleDepositosRetiros() {
        System.out.println("Botón Deposito/Retiros presionado");
    }

    @FXML
    private void handleDctosCxP() {
        System.out.println("Botón Dctos. C x P presionado");
    }

    @FXML
    private void handleComparativo() {
        System.out.println("Botón Comparativo presionado");
    }

    @FXML
    private void handleChequesXEmpr() {
        System.out.println("Botón Cheques x Empr. presionado");
    }

    @FXML
    private void handleChequesXCatego() {
        System.out.println("Botón Cheq. x Catego presionado");
    }

    @FXML
    private void handleCategorias() {
        System.out.println("Botón Categorias presionado");
    }
    
    @FXML
    private void handleDocsCxC() {
        System.out.println("Botón Docs. C x C presionado");
    }

    @FXML
    private void handleGraficosCtaCte() {
        System.out.println("Botón Gráficos Cta Cte presionado");
    }

    @FXML
    private void handleCategoriasSide() {
        System.out.println("Botón Categorias (lateral) presionado");
    }

    @FXML
    private void handleBeneficiariosSide() {
        System.out.println("Botón Beneficiarios (lateral) presionado");
    }

    @FXML
    private void handleSalir() {
        System.out.println("Botón Salir presionado");
    }
}