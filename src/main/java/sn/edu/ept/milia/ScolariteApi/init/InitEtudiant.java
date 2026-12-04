package sn.edu.ept.milia.ScolariteApi.init;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import sn.edu.ept.milia.ScolariteApi.entities.Etudiant;
import sn.edu.ept.milia.ScolariteApi.entities.Genre;
import sn.edu.ept.milia.ScolariteApi.repositories.EtudiantRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Random;


@Slf4j
@RequiredArgsConstructor
//MAX_VALUE pour dire que dans l'ordre init etudiant c'est le dernier
@Order(Integer.MAX_VALUE)
@Profile({"dev", "test"})
//on a cree le package init simple qu'on veut executer au demarrage
//le @Component veut dire que c'est a lui de gerer cette classe
@Component
public class InitEtudiant implements CommandLineRunner {

//    @Value("${scolarite.responsable.email}")
//    private String emailScolarite;
    @Value("${tests.nbEtudiants}")
    private Integer nbEtudiantsToCreate;

    @Value("${tests.tauxHomme}")
    private Double tauxHomme;

    @Value("${tests.tauxSN}")
    private Double tauxSN;

//    @Autowired
    private final EtudiantRepository etudiantRepository;

//    private InitEtudiant(EtudiantRepository etudiantRepository) {
//        this.etudiantRepository = etudiantRepository;
//    } fait directement dans le @RequeryArgsConstructeur en haut
    @Override
    public void run(String... args) throws Exception {

        log.debug("Debut initialisation des etudiants");

        System.out.println("Init etudiant");
//        System.out.println("emailScolarite="+emailScolarite);

        long nbEtudiants = etudiantRepository.count();
        log.info("le nombre d'etudiant en base est : {}", nbEtudiants);

//        System.out.println("Nb etudiant : " + nbEtudiants); on l'a remplace par le log juste en dessus
        if (nbEtudiants == 0) {
            log.warn("Pas d'etudiants en base de donnees");
            log.warn("Debut creation automatique de {} etudiants", nbEtudiantsToCreate);

            for(int i=0; i<nbEtudiantsToCreate; i++){
                Etudiant e = genrerateEtudiant();
                e = etudiantRepository.save(e);
                e.setEmail(genererEmail(e));
                etudiantRepository.save(e);
                log.info("etudiant genere: {}", e);
            }
//            Etudiant e1 = new Etudiant();
//            e1.setNom("Abdou");
//            e1.setPrenom("Ba");
//            e1.setAdresse("Thies");
//            e1.setGenre(Genre.MASCULIN);
//            e1.setDateNaissance(LocalDate.of(2000, 12, 21));
//            e1.setDateInscription(LocalDateTime.now());
//            etudiantRepository.save(e1);
//            System.out.println("Enregistrement effectué : Abdou Ba");
        } else{
            log.warn("Il existe deja des etudiants en base, pas d'initialisation");
        }

//        if (!etudiantRepository.existsByNomAndPrenom("Sokhna", "Sall")) {
//            Etudiant e2 = new Etudiant();
//            e2.setNom("Sokhna");
//            e2.setPrenom("Sall");
//            e2.setAdresse("Dakar");
//            e2.setGenre(Genre.FEMININ);
//            e2.setDateNaissance(LocalDate.of(2003, 10, 28));
//            e2.setDateInscription(LocalDateTime.now());
//            etudiantRepository.save(e2);
//            System.out.println("Enregistrement effectué : Sokhna Sall");
//        }
    }

    private Etudiant genrerateEtudiant() {
        log.debug("Creation aleatoire d'un etudiant");
        Etudiant e = new Etudiant();
        String[] nomsTab;
        String[] prenomsTab;
        Genre genre;
        if(Math.random()<tauxSN){
            e.setIsSenegalais(true);
            nomsTab = DataGenUtils.NOMS_SN;
            if(Math.random()<tauxHomme){
                prenomsTab = DataGenUtils.PRENOMS_H_SN;
                genre = Genre.MASCULIN;
            }else{
                prenomsTab = DataGenUtils.PRENOMS_F_SN;
                genre = Genre.FEMININ;
            }
        }else{
            e.setIsSenegalais(false);
            nomsTab=DataGenUtils.NOMS_AFR;
            if (Math.random()<tauxHomme){
                prenomsTab = DataGenUtils.PRENOMS_H_AFR;
                genre = Genre.MASCULIN;
            }else{
                prenomsTab = DataGenUtils.PRENOMS_F_AFR;
                genre = Genre.FEMININ;
            }
        }
        e.setPrenom(randomValue(prenomsTab));
        e.setNom(randomValue(nomsTab));
        e.setGenre(genre);
        e.setDateNaissance(genererDateNaissance());
        e.setDateInscription(LocalDateTime.now());
        e.setMotDePasse(genererMotDePasse());
        return e;


//       Random random = new Random();
//        if(Math.random()<tauxSN){
//            log.debug("Un senegalais sera cree");
//            int positionNom=random.nextInt(DataGenUtils.NOMS_SN.length);
//           String nom = DataGenUtils.NOMS_SN[positionNom];
//            String nom = randomValue(DataGenUtils.NOMS_SN);
//            log.trace("nom:{}", nom);
////            e.setNom(nom);
////            int positionPrenom;
//
//            if (Math.random()<tauxHomme){
//                log.debug("Un garcon sera cree");
////                positionPrenom=random.nextInt(DataGenUtils.PRENOMS_H_SN.length);
//                String prenom= randomValue(DataGenUtils.PRENOMS_H_SN);
//                String genre=Genre.MASCULIN;
//
//            } else{
//                log.debug("Une fille sera cree");
//                positionPrenom=random.nextInt(DataGenUtils.PRENOMS_F_SN.length);
//                prenom= DataGenUtils.PRENOMS_F_SN[positionPrenom];
//                genre=Genre.FEMININ;
//
//            }
//            log.debug("prenom:{}", prenom);
//            log.debug("genre:{}", genre);
//            e.setPrenom(prenom);
//            e.setGenre(genre);
//        }else{
//            log.debug("Un etranger sera cree");
//            if (Math.random()<tauxHomme){
//                log.debug("Un garcon sera cree");
//            } else{
//                log.debug("Une fille sera cree");
//            }
//        }
    }

    private String randomValue(String[] tab){
        Random random = new Random();
        int position = random.nextInt(tab.length);
        return tab[position];
    }

    private LocalDate genererDateNaissance() {
        Random random = new Random();
        int age = 22 + random.nextInt(14);
        return LocalDate.now().minusYears(age);
    }

    private String genererMotDePasse() {
        String caracteres = "abcdefghijklmnopqrstuvwxyz0123456789";
        String motDePasse = "";
        Random random = new Random();

        for (int i = 0; i < 5; i++) {
            motDePasse += caracteres.charAt(random.nextInt(caracteres.length()));
        }

        return motDePasse;
    }

    private String genererEmail(Etudiant etudiant) {
        String prenom = etudiant.getPrenom().toLowerCase().replace(" ", "");
        String nom = etudiant.getNom().toLowerCase().replace(" ", "");

        return prenom.substring(0, 1) + nom + etudiant.getId() + "@ept.edu.sn";
    }

//    exo
//    on veut que le nombre d'etudiants soit une variable d'environnement ou on peut modifier ces taux, pareil tauxHomme et tauxSN
//    generer la date de naissance pas l'age (22 et 35 ans ), email, mot de passe de 5 caracteres (ajoutez champ mot de pass)
//    pour l'email , le prenom.nom.id, sur l'email on ajoute l'indice par exemple si le nom est Aminata Fall on aura pour l'email afall1@ept.edu.sn
//    A mettre sur github et envoyer le lien 
}
