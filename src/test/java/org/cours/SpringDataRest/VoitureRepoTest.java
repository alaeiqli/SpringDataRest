/*package org.cours.SpringDataRest;

import static org.assertj.core.api.Assertions.assertThat;

import org.cours.SpringDataRest.modele.Voiture;
import org.cours.SpringDataRest.modele.VoitureRepo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

@DataJpaTest
public class VoitureRepoTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    VoitureRepo voitureRepo;

    @Test
    public void ajouterVoiture() {
        Voiture voiture = new Voiture();
        voiture.setMarque("MiolaCar");
        voiture.setModele("Uber");
        voiture.setCouleur("Blanche");
        voiture.setImmatricule("M-2020");
        voiture.setAnnee(2021);
        voiture.setPrix(180000);

        entityManager.persist(voiture);
        entityManager.flush();

        assertThat(voiture.getId()).isNotNull();
    }

    @Test
    public void supprimerVoiture() {
        Voiture v1 = new Voiture();
        v1.setMarque("MiolaCar");
        v1.setModele("Uber");
        v1.setCouleur("Blanche");
        v1.setImmatricule("M-2020");
        v1.setAnnee(2021);
        v1.setPrix(180000);

        Voiture v2 = new Voiture();
        v2.setMarque("MiniCooper");
        v2.setModele("Uber");
        v2.setCouleur("Rouge");
        v2.setImmatricule("C-2020");
        v2.setAnnee(2021);
        v2.setPrix(180000);

        entityManager.persist(v1);
        entityManager.flush();
        entityManager.persist(v2);
        entityManager.flush();

        voitureRepo.deleteAll();
        assertThat(voitureRepo.findAll()).isEmpty();
    }
}*/