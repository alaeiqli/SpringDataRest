package org.cours.SpringDataRest.modele;


import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface VoitureRepo extends CrudRepository<Voiture, Long> {

    // Recherche par modèle
    List<Voiture> findByModele(@Param("modele") String modele);

    // Recherche par couleur
    List<Voiture> findByCouleur(@Param("couleur") String couleur);
}
