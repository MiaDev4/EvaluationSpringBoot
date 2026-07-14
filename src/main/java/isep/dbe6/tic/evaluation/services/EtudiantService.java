package isep.dbe6.tic.evaluation.services;

import isep.dbe6.tic.evaluation.entities.Etudiant;
import isep.dbe6.tic.evaluation.repositories.EtudiantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

//Pour dire à spring que cette classe est un service
@Service

//Pour ne pas ecrire le constructeur
@RequiredArgsConstructor
public class EtudiantService {
    //Pour pouvoir utiliser les methodes de la repository
    private  final EtudiantRepository etudiantRepository;

    //Methode pour ajouter un etudiant dans la base de donnée
    public Etudiant ajouter(Etudiant etudiant){
        return  etudiantRepository.save(etudiant);
    }


    //Methode pour lister les etudiant enregistrés
    public List<Etudiant> lister(){
        return etudiantRepository.findAll();
    }

    //Methode pour Rechercher un etudiant par son id
    public Etudiant etudiantParId(Long id){
        return etudiantRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Etudiant  avec cet email introuvable")) ;
    }

    //Methode pour modifier un etudiant
    public Etudiant modifier(Etudiant etudiant, Long id){
        Etudiant etudiantAModifier = etudiantParId(id);

        etudiantAModifier.setMatricule(etudiant.getMatricule());
        etudiantAModifier.setPrenom(etudiant.getPrenom());
        etudiantAModifier.setNom(etudiant.getNom());
        etudiantAModifier.setEmail(etudiant.getEmail());
        etudiantAModifier.setDateNaissance(etudiant.getDateNaissance());
        etudiantAModifier.setLieuNaissance(etudiant.getLieuNaissance());
        etudiantAModifier.setNationalite(etudiant.getNationalite());

        return etudiantRepository.save(etudiantAModifier);  
    }

    //Methode pour faire la suppression d'un étudiant
    public void supprimer(Long id){
        etudiantRepository.deleteById(id);
    }




}
