package org.cours.SpringDataRest.Controller;

import org.cours.SpringDataRest.modele.Voiture;
import org.cours.SpringDataRest.modele.VoitureRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/voitures") // <-- Correction : Centralise le chemin avec le préfixe /api
public class VoitureController {

    @Autowired
    private VoitureRepo voitureRepo;

    // 1. LIRE TOUTES LES VOITURES -> Répond à GET http://localhost:8081/api/voitures
    @GetMapping
    public Iterable<Voiture> getVoitures() {
        return voitureRepo.findAll();
    }

    // 2. LIRE UNE SEULE VOITURE -> Répond à GET http://localhost:8081/api/voitures/{id}
    @GetMapping("/{id}")
    public Optional<Voiture> getVoitureById(@PathVariable Long id) {
        return voitureRepo.findById(id);
    }

    // 3. AJOUTER UNE VOITURE -> Répond à POST http://localhost:8081/api/voitures
    @PostMapping
    public Voiture ajouterVoiture(@RequestBody Voiture voiture) {
        return voitureRepo.save(voiture);
    }

    // 4. MODIFIER UNE VOITURE -> Répond à PUT http://localhost:8081/api/voitures/{id}
    @PutMapping("/{id}")
    public Voiture modifierVoiture(@PathVariable Long id, @RequestBody Voiture nouvelleVoiture) {
        return voitureRepo.findById(id)
                .map(voiture -> {
                    voiture.setMarque(nouvelleVoiture.getMarque());
                    voiture.setModele(nouvelleVoiture.getModele());
                    voiture.setCouleur(nouvelleVoiture.getCouleur());
                    voiture.setAnnee(nouvelleVoiture.getAnnee());
                    voiture.setPrix(nouvelleVoiture.getPrix());
                    return voitureRepo.save(voiture);
                })
                .orElseGet(() -> {
                    return voitureRepo.save(nouvelleVoiture);
                });
    }

    // 5. SUPPRIMER UNE VOITURE -> Répond à DELETE http://localhost:8081/api/voitures/{id}
    @DeleteMapping("/{id}")
    public void supprimerVoiture(@PathVariable Long id) {
        voitureRepo.deleteById(id);
    }
}