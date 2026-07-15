package isep.dbe6.tic.evaluation.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Utilisateur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    @Column(nullable = false,unique = true)
    private String email;

    @Column(nullable = false)
    private String motPasse;

    private String role;




}
