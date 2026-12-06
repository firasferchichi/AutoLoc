package AutoLoc.domain;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;
import java.util.List;

@Entity
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"}) // proxy LAZY de Vehicle.agence / Employee.agence
@Table(name = "agence")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Agence {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAgence;

    @Column(nullable = false, length = 50)
    private String nom;

    @Column(nullable = false, length = 50)
    private String ville;

    @Column(nullable = false, length = 100)
    private String adresse;

    @Column(nullable = false, length = 20)
    private String telephone;

    // --- Associations ---
    @JsonIgnore // côté inverse : évite la boucle JSON infinie
    @OneToMany(mappedBy = "agence", fetch = FetchType.LAZY)
    private List<Vehicle> vehicules;

    @JsonIgnore // côté inverse : évite la boucle JSON infinie
    @OneToMany(mappedBy = "agence", fetch = FetchType.LAZY)
    private List<Employee> employes;
}