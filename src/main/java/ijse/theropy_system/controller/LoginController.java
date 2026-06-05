package ijse.theropy_system.controller;

import ijse.theropy_system.bo.custom.BOFactory;
import ijse.theropy_system.bo.custom.LoginBO;
import ijse.theropy_system.dto.LoginDTO;
import ijse.theropy_system.exception.LoginException;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import ijse.theropy_system.HelloApplication;

import java.io.IOException;

public class LoginController {

    @FXML
    private ToggleButton btnAdmin;

    @FXML
    private ToggleButton btnTherapist;

    @FXML
    private TextField txtUsername;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private TextField txtPasswordVisible;

    @FXML
    private Button btnTogglePassword;

    @FXML
    private Button btnLogin;

    private boolean passwordVisible = false;


    private final LoginBO loginBO = (LoginBO) BOFactory.getInstance().getBOFactory(BOFactory.BOTypes.LOGIN);

    private String selectedRole = "Admin";

    @FXML
    public void initialize() {
        btnAdmin.setSelected(true);

        btnAdmin.setOnAction(event -> {
            selectedRole = "Admin";
            txtUsername.setPromptText("Username");
        });

        btnTherapist.setOnAction(event -> {
            selectedRole = "Receptionist";
            txtUsername.setPromptText("Name");
        });

        btnLogin.setOnAction(event -> handleLogin());

        // Password visible field එක password field එකට bind කරන්න
        txtPasswordVisible.textProperty().bindBidirectional(txtPassword.textProperty());

        btnTogglePassword.setOnAction(e -> {
            passwordVisible = !passwordVisible;
            if (passwordVisible) {
                txtPasswordVisible.setManaged(true);
                txtPasswordVisible.setVisible(true);
                txtPassword.setManaged(false);
                txtPassword.setVisible(false);
                btnTogglePassword.setText("😊");
            } else {
                txtPassword.setManaged(true);
                txtPassword.setVisible(true);
                txtPasswordVisible.setManaged(false);
                txtPasswordVisible.setVisible(false);
                btnTogglePassword.setText("👁");
            }
        });
    }

    private void handleLogin() {
        String username = txtUsername.getText().trim();
        String password = txtPassword.getText().trim();

        try {
            LoginDTO loginDTO = loginBO.authenticate(username, password, selectedRole);

            HelloApplication.setCurrentUserRole(loginDTO.getRole());
            HelloApplication.setCurrentUsername(
                    "Admin".equals(loginDTO.getRole()) ? loginDTO.getUsername() : username);

            Stage stage = (Stage) btnLogin.getScene().getWindow();
            HelloApplication.loadLayout(stage);

        } catch (LoginException e) {
            showAlert(Alert.AlertType.ERROR, "Login Failed", e.getMessage());
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error", "An unexpected error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
