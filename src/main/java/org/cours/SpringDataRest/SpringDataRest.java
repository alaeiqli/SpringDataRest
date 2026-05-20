package org.cours.SpringDataRest;


import org.cours.SpringDataRest.modele.Proprietaire;
import org.cours.SpringDataRest.modele.ProprietaireRepo;
import org.cours.SpringDataRest.modele.Voiture;
import org.cours.SpringDataRest.modele.VoitureRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringDataRest {

	@Autowired
	private VoitureRepo repository;

	@Autowired                          // 👈 Ajoute ceci
	private ProprietaireRepo proprietaireRepo;

	public static void main(String[] args) {
		SpringApplication.run(SpringDataRest.class, args);
	}

	@Bean
	CommandLineRunner runner() {
		return args -> {

			// 1️⃣ Créer les propriétaires
			Proprietaire p1 = new Proprietaire("Ali", "Hassan");
			Proprietaire p2 = new Proprietaire("Najat", "Bani");

			// 2️⃣ Sauvegarder les propriétaires EN PREMIER
			proprietaireRepo.save(p1);
			proprietaireRepo.save(p2);

			// 3️⃣ Créer les voitures en leur assignant un propriétaire
			repository.save(new Voiture("Toyota", "Corolla", "Grise", "A-1-9090", 2018, 95000, p1));
			repository.save(new Voiture("Ford",   "Fiesta",  "Rouge", "A-2-8090", 2015, 90000, p1));
			repository.save(new Voiture("Honda",  "CRV",     "Bleu",  "A-3-7090", 2016, 140000, p2));
		};
	}
}
