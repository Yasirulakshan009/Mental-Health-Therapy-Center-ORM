package ijse.theropy_system.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProgramDTO {
    private String id;
    private String name;
    private String description;
    private int durationWeeks;
    private BigDecimal fee;
}