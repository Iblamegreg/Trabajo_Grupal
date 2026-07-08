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

