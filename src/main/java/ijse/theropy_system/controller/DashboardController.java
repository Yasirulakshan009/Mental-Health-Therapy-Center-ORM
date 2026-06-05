package ijse.theropy_system.controller;

import ijse.theropy_system.bo.custom.*;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ResourceBundle;

public class DashboardController implements Initializable {

    @FXML
    private Label lblPatients;

    @FXML
    private Label lblDoctors;

    @FXML
    private Label lblAppointments;

    @FXML
    private Label lblSessions;

    private final PatientBO patientBO = (PatientBO) BOFactory.getInstance().getBOFactory(BOFactory.BOTypes.PATIENT);
    private final TherapistBO therapistBO = (TherapistBO) BOFactory.getInstance().getBOFactory(BOFactory.BOTypes.THERAPIST);
    private final SessionBO sessionBO = (SessionBO) BOFactory.getInstance().getBOFactory(BOFactory.BOTypes.SESSION);
    private final ProgramBO programBO = (ProgramBO) BOFactory.getInstance().getBOFactory(BOFactory.BOTypes.PROGRAM);

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        loadDashboardData();
    }

    private void loadDashboardData() {
        try {
            long patientCount = patientBO.getPatientCount();
            long therapistCount = therapistBO.getTherapistCount();
            long sessionCount = sessionBO.getSessionCount();
            long programCount = programBO.getProgramCount();

            lblPatients.setText(String.valueOf(patientCount));
            lblDoctors.setText(String.valueOf(therapistCount));
            lblAppointments.setText(String.valueOf(sessionCount));
            lblSessions.setText(String.valueOf(programCount));

        } catch (Exception e) {
            lblPatients.setText("0");
            lblDoctors.setText("0");
            lblAppointments.setText("0");
            lblSessions.setText("0");
            e.printStackTrace();
        }
    }
}
