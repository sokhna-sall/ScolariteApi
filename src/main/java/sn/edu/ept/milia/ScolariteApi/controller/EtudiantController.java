package sn.edu.ept.milia.ScolariteApi.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.edu.ept.milia.ScolariteApi.entities.Etudiant;
import sn.edu.ept.milia.ScolariteApi.services.EtudiantService;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@RestController
@RequestMapping("/etudiants")

public class EtudiantController {
    private final EtudiantService etudiantService;

    @Operation(
            summary = "Liste les etudiants",
            description = "Retourne la liste de tous les etudiants de l'ecole" )
    @GetMapping
    public List<Etudiant> getAll(){
        return etudiantService.getAllEtudiants();
    }

    @GetMapping("/{id}")
    public Etudiant getById(@PathVariable Integer id){
        Optional<Etudiant> res=etudiantService.findById(id);
        if(res.isPresent()){
            Etudiant etudiant= res.get();
            return etudiant;
        }
        return null;
    }

    @PostMapping
    public void createEtudiant(@RequestBody Etudiant e){
        etudiantService.create(e);
    }

    @PutMapping
    public void modifEtudiant(@RequestBody Etudiant e){
        etudiantService.update(e);
    }
    
//    @PostMapping
//    public Etudiant create(@RequestBody Etudiant etudiant) {
//        return etudiantService.save(etudiant);
//    }

//    @PutMapping("/{id}")
//    public Etudiant update(@PathVariable Integer id, @RequestBody Etudiant values) {
//        Optional<Etudiant> existing = etudiantService.findById(id);
//        if (existing.isEmpty()) {
//            return null;
//        }
//
//        Etudiant etudiant = existing.get();
//        etudiant.setNom(values.getNom());
//        etudiant.setPrenom(values.getPrenom());
//        etudiant.setAdresse(values.getAdresse());
//        etudiant.setGenre(values.getGenre());
//        etudiant.setDateNaissance(values.getDateNaissance());
//        etudiant.setDateInscription(values.getDateInscription());
//
//        return etudiantService.save(etudiant);
//    }
//
//    @DeleteMapping("/{id}")
//    public void delete(@PathVariable Integer id) {
//        if (etudiantService.findById(id).isEmpty()) {
//            return;
//        }
//        etudiantService.deleteById(id);
//    }
}

