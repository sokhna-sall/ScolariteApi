package sn.edu.ept.milia.ScolariteApi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.edu.ept.milia.ScolariteApi.entities.Etudiant;

import java.util.List;
import java.util.Optional;

public interface EtudiantRepository extends JpaRepository<Etudiant, Integer> {
    boolean existsByNomAndPrenom(String nom, String prenom);



//    List<Etudiant> findByNom(String nom);
//
//    Optional<Etudiant> findByPrenom(String prenom);
}
