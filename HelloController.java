package org.example.demo;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    private TextField txtCodigo;

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtMarca;

    @FXML
    private TextField txtPrecio;

    @FXML
    private TextField txtStock;

    @FXML
    private Label lblMensaje;
    private Electrodomestico electrodomestico;
    @FXML
    public void guardar() {

        electrodomestico = new Electrodomestico(
                txtCodigo.getText(),
                txtNombre.getText(),
                txtMarca.getText(),
                Double.parseDouble(txtPrecio.getText()),
                Integer.parseInt(txtStock.getText())
        );

        lblMensaje.setText("Electrodoméstico guardado correctamente.");
    }

