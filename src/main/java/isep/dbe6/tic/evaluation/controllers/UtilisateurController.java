package isep.dbe6.tic.evaluation.controllers;

import io.swagger.v3.oas.annotations.Parameter;
import isep.dbe6.tic.evaluation.dto.Authentification;
import isep.dbe6.tic.evaluation.dto.Inscription;
import isep.dbe6.tic.evaluation.services.UtilisateurService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody; // <-- celle-ci !
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/auth")
public class UtilisateurController {
    private final UtilisateurService utilisateurService;

    @PostMapping("/register")
    public ResponseEntity<Void> inscription(@RequestBody Inscription inscription) throws Exception {
        System.out.println(inscription);

        utilisateurService.inscrire(inscription);
        return ResponseEntity.status(201).build();
    }

    @PostMapping("/login")
    public ResponseEntity<Authentification> login(@RequestBody Authentification request){
        return utilisateurService.authenifier(request);
    }
}