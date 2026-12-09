package AutoLoc.domain;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "client")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idClient;

    @Column(nullable = false, length = 50)
    private String nom;

    @Column(nullable = false, length = 50)
    private String prenom;

    @Column(unique = true, length = 100) // facultatif
    private String email;

    @Column(length = 20) // facultatif
    private String telephone;

    @Column(unique = true, length = 50) // non fourni par le ClientRequestDto
    private String numPermis;

    @Column(nullable = false)
    private LocalDate dateInscription;

    // --- Association ---
    @JsonIgnore // côté inverse : évite la boucle JSON infinie
    @OneToMany(mappedBy = "client", cascade = CascadeType.PERSIST, fetch = FetchType.LAZY)
    private List<Reservation> reservations;
}