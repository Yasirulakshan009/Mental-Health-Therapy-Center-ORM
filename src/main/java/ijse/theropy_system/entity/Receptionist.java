package ijse.theropy_system.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "receptionist")
@Getter
@Setter
@NoArgsConstructor
@ToString(of = {"id", "name"})
public class Receptionist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String password;

    public Receptionist(String name, String password) {
        this.name = name;
        this.password = password;
    }
}