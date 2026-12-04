package sn.edu.ept.milia.ScolariteApi.services;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import sn.edu.ept.milia.ScolariteApi.entities.Etudiant;
import sn.edu.ept.milia.ScolariteApi.repositories.EtudiantRepository;

import java.util.List;
import java.util.Optional;

//c'est au service de demander au repository
@RequiredArgsConstructor
@Service
public class EtudiantService {

    private final EtudiantRepository etudiantRepository;

    public List<Etudiant> getAllEtudiants(){
        return etudiantRepository.findAll();
    }
//le Optional suivant c'est soit vide ou soit contient un elemenent (c'est 0 ou 1)
    public Optional<Etudiant> findById(Integer id){

        return etudiantRepository.findById(id);
    }


    public void create(Etudiant e) {
        etudiantRepository.save(e);
    }

    public void update(Etudiant e) {
        etudiantRepository.save(e);
    }

//    public List<Etudiant> findByNom(String nom){
//        return etudiantRepository.findByNom(nom);
//    }
//
//    public Optional<Etudiant> findByPrenom(String prenom){
//        return etudiantRepository.findByPrenom(prenom);
//    }
//
//    public Etudiant save(Etudiant etudiant) {
//        return etudiantRepository.save(etudiant);
//    }
//
//    public void deleteById(Integer id) {
//        etudiantRepository.deleteById(id);
//    }

}
