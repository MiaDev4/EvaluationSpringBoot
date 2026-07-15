package isep.dbe6.tic.evaluation.services;

import isep.dbe6.tic.evaluation.dto.Authentification;
import isep.dbe6.tic.evaluation.dto.Inscription;
import isep.dbe6.tic.evaluation.entities.Utilisateur;
import isep.dbe6.tic.evaluation.repositories.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class UtilisateurService {
    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;

    public void inscrire(Inscription inscription) throws Exception {
        Optional<Utilisateur> user = utilisateurRepository.findByEmail(inscription.email());
        String motPassHach = passwordEncoder.encode(inscription.motPasse());
        if (user.isPresent()){
            throw new Exception("l'utilisateur existe déjà");
        }
            Utilisateur users = Utilisateur.builder()
                    .nom(inscription.nom())
                    .email(inscription.email())
                    .motPasse(motPassHach)
                    .role(inscription.roles())
                    .build();
            utilisateurRepository.save(users);

    }

    public ResponseEntity<Authentification> authenifier(Authentification auth){
        Utilisateur utilisateur = utilisateurRepository.findByEmail(auth.email())
                .orElseThrow(()-> new RuntimeException("Email ou mot de passe incorrect"));
        if (!passwordEncoder.matches(auth.motPasse(), utilisateur.getMotPasse())){
            throw new RuntimeException("Email ou mot de passe incorrect");
        }
        return ResponseEntity.ok(auth) ;

    }

}
