package ijse.theropy_system.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PaymentDTO {
    private int id;
    private BigDecimal amount;
    private LocalDate date;
    private String status;
    private String paymentMethod;
    private String invoiceNumber;
    private String patientId;
    private String patientName;
    private String programId;
    private String programName;
    private int sessionId;
}