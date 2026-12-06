package AutoLoc.domain;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "equipement")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Equipement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEquipement;

    @Column(nullable = false, length = 100)
    private String libelle;

    // --- Association ---
    @JsonIgnore // côté inverse : évite la boucle JSON infinie
    @ManyToMany(mappedBy = "equipements", fetch = FetchType.LAZY)
    private List<Vehicle> vehicules;
}