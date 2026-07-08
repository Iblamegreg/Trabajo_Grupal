package controlador;

import dao.UsuarioDAO;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {
    @FXML private TextField txtUsuario;
    @FXML private PasswordField txtClave;
    @FXML private Label lblMensaje;

    private UsuarioDAO dao = new UsuarioDAO();

    @FXML
    public void ingresar() {
        String user = txtUsuario.getText();
        String pass = txtClave.getText();

        if (user.isEmpty() || pass.isEmpty()) {
            lblMensaje.setText("Llene todos los campos");
            return;
        }

        if (dao.validarAcceso(user, pass)) {
            lblMensaje.setText("¡Bienvenido al Sistema!");
            // Aquí el arquitecto luego conectará para abrir el menú principal
        } else {
            lblMensaje.setText("Credenciales incorrectas");
        }
    }
}

public class ProductoController {

    private final ProductoDAOImpl dao = new ProductoDAOImpl();

    private boolean validarFormulario() {

        if (!txtCodigo.getText().matches("[A-Za-z0-9]{3,10}")) {
            mostrarAlerta("El código debe contener entre 3 y 10 caracteres alfanuméricos.");
            return false;
        }

        if (txtNombre.getText().trim().isEmpty()) {
            mostrarAlerta("Debe ingresar el nombre del producto.");
            return false;
        }

        if (txtMarca.getText().trim().isEmpty()) {
            mostrarAlerta("Debe ingresar la marca.");
            return false;
        }

        if (cbCategoria.getValue() == null) {
            mostrarAlerta("Debe seleccionar una categoría.");
            return false;
        }

        try {
            double precio = Double.parseDouble(txtPrecio.getText());
            if (precio <= 0) {
                mostrarAlerta("El precio debe ser mayor que cero.");
                return false;
            }
        } catch (NumberFormatException e) {
            mostrarAlerta("El precio debe ser un número válido.");
            return false;
        }

        try {
            int stock = Integer.parseInt(txtStock.getText());
            if (stock < 0) {
                mostrarAlerta("El stock no puede ser negativo.");
                return false;
            }
        } catch (NumberFormatException e) {
            mostrarAlerta("El stock debe ser un número entero.");
            return false;
        }

        try {
            int garantia = Integer.parseInt(txtGarantia.getText());
            if (garantia < 0) {
                mostrarAlerta("La garantía no puede ser negativa.");
                return false;
            }
        } catch (NumberFormatException e) {
            mostrarAlerta("La garantía debe ser un número entero.");
            return false;
        }

        return true;
    }

    private void mostrarAlerta(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);
        alerta.setTitle("Error de validación");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    private ObservableList<Producto> listaProductos =
            FXCollections.observableArrayList();

    @FXML
    private TextField txtCodigo;

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtMarca;

    @FXML
    private ComboBox<String> cbCategoria;

    @FXML
    private TextField txtPrecio;

    @FXML
    private TextField txtStock;

    @FXML
    private TextField txtGarantia;

    @FXML
    private CheckBox chkDisponible;

    @FXML
    private TableView<Producto> tblProductos;

    @FXML
    private TableColumn<Producto, String> colCodigo;

    @FXML
    private TableColumn<Producto, String> colNombre;

    @FXML
    private TableColumn<Producto, String> colMarca;

    @FXML
    private TableColumn<Producto, String> colCategoria;

    @FXML
    private TableColumn<Producto, Double> colPrecio;

    @FXML
    private TableColumn<Producto, Integer> colStock;

    @FXML
    private TableColumn<Producto, Boolean> colDisponible;

    @FXML
    private void guardar() {

        if (!validarFormulario()) {
            return;
        }

        try {

            Producto producto = new Producto(
                    txtCodigo.getText(),
                    txtNombre.getText(),
                    txtMarca.getText(),
                    cbCategoria.getValue(),
                    Double.parseDouble(txtPrecio.getText()),
                    Integer.parseInt(txtStock.getText()),
                    Integer.parseInt(txtGarantia.getText()),
                    chkDisponible.isSelected()
            );

            dao.guardar(producto);

            Alert alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Éxito");
            alerta.setHeaderText(null);
            alerta.setContentText("Producto guardado correctamente");
            alerta.showAndWait();

            cargarProductos();

        } catch (Exception e) {

            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Error");
            alerta.setHeaderText(null);
            alerta.setContentText(e.getMessage());
            alerta.showAndWait();
        }
    }
}

