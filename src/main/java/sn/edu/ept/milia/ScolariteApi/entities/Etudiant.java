package sn.edu.ept.milia.ScolariteApi.entities;
import java.time.LocalDate;
import java.time.LocalDateTime;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

@Entity
public class Etudiant {
    @Schema(
            description = "identifiant de L'etudiant, doit etre unique",
            example = "5"
    )

    @Id
//    pour dire a la base d'autoincrementer l'Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Schema(
            description = "Le nom de de l'etudiant (obligatoire)",
            example = "Sall"
    )

    private String nom;

    @Schema(
            description = "Le prenom de de l'etudiant (obligatoire)",
            example = "Adja"
    )
    private String prenom;
    private String email;
    private String motDePasse;

    private String adresse;

    @Schema(
            description = "Numero de telephome de l'etudiant ou d'un de ses parents",
            example = "+221 XX XXX XX XX"
    )
    private String telephone;

    @Enumerated(EnumType.STRING)
    private Genre genre;
    private LocalDate dateNaissance;
    private LocalDateTime dateInscription;

    private Boolean isSenegalais;

    @Override
    public String toString() {
        return "id="+id+"prenom:"+prenom+"senegalais:"+isSenegalais+"genre:"+genre;
    }

//    public void setId(Integer id) {
//        this.id = id;
//    }
//    public void setNom(String nom) {
//        this.nom = nom;
//
//    }
//    public void setPrenom(String prenom) {
//        this.prenom = prenom;
//    }
//    public void setAdresse(String adresse) {
//        this.adresse = adresse;
//    }
//    public void setDateNaissance(LocalDate dateNaissance) {
//        this.dateNaissance = dateNaissance;
//    }
//    public void setDateInscription(LocalDateTime dateInscription) {
//        this.dateInscription = dateInscription;
//    }
//    public Integer getId() {
//        return id;
//    }
//    public String getNom() {
//        return nom;
//    }
//    public String getPrenom() {
//        return prenom;
//    }
//    public String getAdresse() {
//        return adresse;
//    }
//    public LocalDate getDateNaissance() {
//        return dateNaissance;
//    }
//    public LocalDateTime getDateInscription() {
//        return dateInscription;
//    }
//}
}
