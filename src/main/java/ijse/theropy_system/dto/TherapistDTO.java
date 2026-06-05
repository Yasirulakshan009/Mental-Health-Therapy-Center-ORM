package ijse.theropy_system.dto;

import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TherapistDTO {
    private String id;
    private String name;
    private String specialization;
    private String phone;
    private LocalDate hireDate;
    private String availability;
    private List<String> programIds;
}