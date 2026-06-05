package ijse.theropy_system.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "therapy_program")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(of = {"id", "name", "fee"})
public class TheropyPrograms {

    @Id
    private String id;

    @Column(nullable = false)
    private String name;

    @Column
    private String description;

    @Column(name = "duration_weeks")
    private int durationWeeks;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal fee;

    @ManyToMany(mappedBy = "programs", fetch = FetchType.LAZY)
    @Builder.Default
    private List<Therapist> therapists = new ArrayList<>();

    @ManyToMany(mappedBy = "programs", fetch = FetchType.LAZY)
    @Builder.Default
    private List<Patient> patients = new ArrayList<>();

    @OneToMany(mappedBy = "program", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default
    private List<TherapySessions> sessions = new ArrayList<>();
}