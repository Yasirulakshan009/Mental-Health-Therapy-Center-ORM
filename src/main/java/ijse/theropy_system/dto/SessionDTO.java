package ijse.theropy_system.dto;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SessionDTO {
    private int id;
    private LocalDate date;
    private LocalTime time;
    private String status;
    private String notes;
    private String room;
    private String therapistId;
    private String therapistName;
    private String patientId;
    private String patientName;
    private String programId;
    private String programName;
}