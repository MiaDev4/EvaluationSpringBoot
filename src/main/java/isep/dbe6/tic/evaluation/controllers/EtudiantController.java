package isep.dbe6.tic.evaluation.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import isep.dbe6.tic.evaluation.entities.Etudiant;
import isep.dbe6.tic.evaluation.repositories.EtudiantRepository;
import isep.dbe6.tic.evaluation.services.EtudiantService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@Tag(name = "Gestion Etudiant",description = "Gestion des étudiants de l'ISEP-AT ")
public class EtudiantController {

    //Injecter le service
    private final EtudiantService etudiantService;
    private EtudiantRepository etudiantRepository;

    public EtudiantController(EtudiantService etudiantService ,EtudiantRepository etudiantRepository) {
        this.etudiantService = etudiantService;
        this.etudiantRepository=etudiantRepository;
    }

    @PostMapping("/etudiants")
    @Operation(summary = "Ajouter Etudiant",responses = {
            @ApiResponse(description = "Création réussie",responseCode = "201"),
            },description = "Ajouter un etudiant dans la base si tous les contraintes sont vérifiées")

    public ResponseEntity<?> ajout(
            @Parameter(description = "Tous les informations de l'étudiant",required = true)
            @RequestBody Etudiant etudiant){
        //si les champs sont renseignés
        if (etudiant.getMatricule() == null || etudiant.getMatricule().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Le matricule est obligatoire");
        }
        if (etudiant.getPrenom() == null || etudiant.getPrenom().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Le prenom est obligatoire");
        }
        if (etudiant.getNom() == null || etudiant.getNom().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Le nom est obligatoire");
        }
        if (etudiant.getEmail() == null || etudiant.getEmail().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("L'email est obligatoire");
        }
        if (etudiant.getDateNaissance() == null) {
            return ResponseEntity.badRequest().body("La date de naissance est obligatoire");
        }
        if (etudiant.getLieuNaissance() == null || etudiant.getLieuNaissance().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Le lieu de naissance est obligatoire");
        }
        if (etudiant.getNationalite() == null || etudiant.getNationalite().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("La nationalité est obligatoire");
        }

        //Si l'email existe
        if (etudiantRepository.existsByEmailAndIdNot(etudiant.getEmail(),etudiant.getId())){
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Email déjà existant");
        }

        //Si le matricule existe
        if (etudiantRepository.existsByMatricule(etudiant.getMatricule())){
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Matricule déjà existant");
        }

        return ResponseEntity.ok(etudiantService.ajouter(etudiant));
    }

    @GetMapping("/etudiants")
    @Operation(
            summary = "Liste Etudiant",
            description = "Lister des étudiant de la base de donnée",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Lites de étudiant fourni"
                    )
            }
    )
    public ResponseEntity<?> liste(){
        return ResponseEntity.ok(etudiantService.lister());
    }

    @PutMapping("/etudiants/{id}")
    @Operation(
            summary = "Modifier Etudiant",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Modification réussi"
                    )
            },
            description = "Modifier un etudiant s'il existe dans la base de donnée"
    )
    public ResponseEntity<?> modifierEtudiant(
            @Parameter(description = "Tous les informations de l'étudiant à modifier",required = true)
            @RequestBody Etudiant etudiant ,@PathVariable Long id){
        if (etudiantRepository.existsByEmailAndIdNot(etudiant.getEmail(), id)){
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Email déjà existant");
        }
        return ResponseEntity.ok(etudiantService.modifier(etudiant,id));
    }

    @GetMapping("/etudiants/{id}")
    @Operation(
            summary = "Recherche Etudiant",
            description = "Rechercher un etudiant par son id"
    )
    public ResponseEntity<?> etudiantPar_Id(
            @Parameter(description = "Identifiant de l'etudiant à rechercher",example = "1")
            @PathVariable Long id){
        if (etudiantRepository.existsById(id)){
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Etudiant  avec cet email introuvable");
        }
        return ResponseEntity.ok(etudiantService.etudiantParId(id));
    }

    @DeleteMapping("/etudiants/{id}")
    @Operation(
            summary = "Suppression",
            description = "Suppression d'un étudiant par son id",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Suppression réussi"
                    )
            }
    )
    public void supprimer(
            @Parameter(description = "Identifiant de l'etudiant à supprimer",example = "1")
            @PathVariable Long id){

        etudiantService.supprimer(id);
    }


}
