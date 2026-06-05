package ijse.theropy_system.controller;

import ijse.theropy_system.bo.custom.BOFactory;
import ijse.theropy_system.bo.custom.PaymentBO;
import ijse.theropy_system.bo.custom.SessionBO;
import ijse.theropy_system.dto.PaymentDTO;
import ijse.theropy_system.dto.SessionDTO;
import ijse.theropy_system.exception.PaymentException;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.math.BigDecimal;
import java.net.URL;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;

public class PaymentController implements Initializable {

    @FXML private ComboBox<String> cmbSession;
    @FXML private ComboBox<String> cmbMethod;
    @FXML private ComboBox<String> cmbStatus;
    @FXML private TextField txtAmount;
    @FXML private TextField txtPatient;
    @FXML private TextField txtProgram;
    @FXML private DatePicker dpDate;
    @FXML private TextField txtInvoice;
    @FXML private Button btnSave;
    @FXML private Button btnUpdate;
    @FXML private Button btnClear;
    @FXML private TableView<PaymentDTO> tblPayments;

    private final PaymentBO paymentBO = (PaymentBO) BOFactory.getInstance().getBOFactory(BOFactory.BOTypes.PAYMENT);
    private final SessionBO sessionBO = (SessionBO) BOFactory.getInstance().getBOFactory(BOFactory.BOTypes.SESSION);

    private int selectedPaymentId = -1;
    private List<SessionDTO> sessionList;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        setupComboBoxes();
        setupTable();
        loadTableData();

        cmbSession.setOnAction(e -> fillFromSession());
        btnSave.setOnAction(e -> savePayment());
        btnUpdate.setOnAction(e -> updatePayment());
        btnClear.setOnAction(e -> clearFields());

        tblPayments.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal != null) fillFields(newVal);
        });
    }

    private void setupComboBoxes() {
        cmbMethod.setItems(FXCollections.observableArrayList(
                "Cash", "Card", "Bank Transfer", "Cheque"
        ));
        cmbStatus.setItems(FXCollections.observableArrayList(
                "PENDING", "COMPLETED", "FAILED"
        ));
        cmbStatus.setValue("COMPLETED");

        try {
            sessionList = sessionBO.getAllSessions();
            ObservableList<String> sessions = FXCollections.observableArrayList();
            for (SessionDTO s : sessionList) {
                sessions.add(String.valueOf(s.getId()));
            }
            cmbSession.setItems(sessions);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void fillFromSession() {
        int index = cmbSession.getSelectionModel().getSelectedIndex();
        if (index < 0 || sessionList == null) return;

        SessionDTO s = sessionList.get(index);
        txtPatient.setText(s.getPatientName());
        txtProgram.setText(s.getProgramName());
    }

    private void setupTable() {
        TableColumn<PaymentDTO, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<PaymentDTO, String> colPatient = new TableColumn<>("Patient");
        colPatient.setCellValueFactory(new PropertyValueFactory<>("patientName"));

        TableColumn<PaymentDTO, String> colProgram = new TableColumn<>("Program");
        colProgram.setCellValueFactory(new PropertyValueFactory<>("programName"));

        TableColumn<PaymentDTO, BigDecimal> colAmount = new TableColumn<>("Amount (Rs.)");
        colAmount.setCellValueFactory(new PropertyValueFactory<>("amount"));

        TableColumn<PaymentDTO, String> colMethod = new TableColumn<>("Method");
        colMethod.setCellValueFactory(new PropertyValueFactory<>("paymentMethod"));

        TableColumn<PaymentDTO, String> colStatus = new TableColumn<>("Status");
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        TableColumn<PaymentDTO, LocalDate> colDate = new TableColumn<>("Date");
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));

        TableColumn<PaymentDTO, String> colInvoice = new TableColumn<>("Invoice No.");
        colInvoice.setCellValueFactory(new PropertyValueFactory<>("invoiceNumber"));

        tblPayments.getColumns().clear();
        tblPayments.getColumns().addAll(colId, colPatient, colProgram, colAmount, colMethod, colStatus, colDate, colInvoice);
    }

    private void loadTableData() {
        try {
            List<PaymentDTO> payments = paymentBO.getAllPayments();
            tblPayments.setItems(FXCollections.observableArrayList(payments));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void savePayment() {
        try {
            if (cmbSession.getSelectionModel().getSelectedIndex() < 0) {
                showAlert(Alert.AlertType.WARNING, "Warning", "select session!");
                return;
            }
            if (cmbMethod.getValue() == null) {
                showAlert(Alert.AlertType.WARNING, "Warning", "select payment method!");
                return;
            }
            if (txtAmount.getText().trim().isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Warning", "insert amount!");
                return;
            }

            int index = cmbSession.getSelectionModel().getSelectedIndex();
            SessionDTO session = sessionList.get(index);

            PaymentDTO dto = new PaymentDTO();
            dto.setSessionId(session.getId());
            dto.setPatientId(session.getPatientId());
            dto.setProgramId(session.getProgramId());
            dto.setPaymentMethod(cmbMethod.getValue());
            dto.setStatus(cmbStatus.getValue());
            dto.setAmount(new BigDecimal(txtAmount.getText().trim()));
            dto.setDate(dpDate.getValue() != null ? dpDate.getValue() : LocalDate.now());

            if (paymentBO.processPayment(dto)) {
                showAlert(Alert.AlertType.INFORMATION, "Success", "Payment Success!");
                clearFields();
                loadTableData();
            }
        } catch (PaymentException e) {
            showAlert(Alert.AlertType.ERROR, "Error", e.getMessage());
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Amount is invalid!");
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Failed: " + e.getMessage());
        }
    }

    private void updatePayment() {
        try {
            if (selectedPaymentId == -1) {
                showAlert(Alert.AlertType.WARNING, "Warning", "select the payment!");
                return;
            }
            if (txtAmount.getText().trim().isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Warning", "insert amount!");
                return;
            }

            PaymentDTO dto = new PaymentDTO();
            dto.setId(selectedPaymentId);
            dto.setAmount(new BigDecimal(txtAmount.getText().trim()));
            dto.setDate(dpDate.getValue() != null ? dpDate.getValue() : LocalDate.now());
            dto.setPaymentMethod(cmbMethod.getValue());
            dto.setStatus(cmbStatus.getValue());

            if (paymentBO.updatePayment(dto)) {
                showAlert(Alert.AlertType.INFORMATION, "Success", "Payment update විය!");
                clearFields();
                loadTableData();
            }
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Amount හරියට ඇතුළු කරන්න!");
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Failed: " + e.getMessage());
        }
    }

    private void fillFields(PaymentDTO dto) {
        selectedPaymentId = dto.getId();
        txtAmount.setText(dto.getAmount() != null ? dto.getAmount().toString() : "");
        dpDate.setValue(dto.getDate());
        cmbMethod.setValue(dto.getPaymentMethod());
        cmbStatus.setValue(dto.getStatus());
        txtInvoice.setText(dto.getInvoiceNumber() != null ? dto.getInvoiceNumber() : "");
        txtPatient.setText(dto.getPatientName() != null ? dto.getPatientName() : "");
        txtProgram.setText(dto.getProgramName() != null ? dto.getProgramName() : "");
    }

    private void clearFields() {
        selectedPaymentId = -1;
        cmbSession.setValue(null);
        cmbMethod.setValue(null);
        cmbStatus.setValue("COMPLETED");
        txtAmount.clear();
        txtPatient.clear();
        txtProgram.clear();
        txtInvoice.clear();
        dpDate.setValue(null);
        tblPayments.getSelectionModel().clearSelection();
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}