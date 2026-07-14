package isep.dbe6.tic.evaluation.repositories;

import isep.dbe6.tic.evaluation.entities.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant,Long> {

    boolean existsByEmailAndIdNot(String email,Long id);

    boolean existsByMatricule(String matricule);

    Optional<Etudiant> findById(Long id);

    List<Etudiant> findAll();

    void deleteById(Long id);
}
