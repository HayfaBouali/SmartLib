package tn.essat.smartlibserver.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tn.essat.smartlibserver.entity.Adherent;
import tn.essat.smartlibserver.entity.Emprunt;
import tn.essat.smartlibserver.entity.Livre;
import tn.essat.smartlibserver.repository.AdherentRepository;
import tn.essat.smartlibserver.repository.EmpruntRepository;
import tn.essat.smartlibserver.repository.LivreRepository;

import java.time.LocalDate;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(LivreRepository livreRepository,
                                      AdherentRepository adherentRepository,
                                      EmpruntRepository empruntRepository) {
        return args -> {
            // La base est persistante : on n'insère que si elle est vide
            if (livreRepository.count() > 0) {
                return;
            }

            // 5 livres
            Livre l1 = livreRepository.save(new Livre("9780132350884", "Clean Code", "Robert C. Martin", "Informatique", 3));
            Livre l2 = livreRepository.save(new Livre("9780201633610", "Design Patterns", "Erich Gamma", "Informatique", 2));
            Livre l3 = livreRepository.save(new Livre("9782070360024", "L'Etranger", "Albert Camus", "Roman", 4));
            Livre l4 = livreRepository.save(new Livre("9782070413119", "Le Petit Prince", "Antoine de Saint-Exupery", "Roman", 5));
            Livre l5 = livreRepository.save(new Livre("9782253004226", "Les Miserables", "Victor Hugo", "Roman", 1));

            // 3 adhérents
            Adherent a1 = adherentRepository.save(new Adherent("Ben Ali", "Sana", "sana.benali@essat.tn"));
            Adherent a2 = adherentRepository.save(new Adherent("Trabelsi", "Mohamed", "mohamed.trabelsi@essat.tn"));
            Adherent a3 = adherentRepository.save(new Adherent("Gharbi", "Yosra", "yosra.gharbi@essat.tn"));

            // 3 emprunts, dont un déjà rendu
            LocalDate aujourdhui = LocalDate.now();
            empruntRepository.save(new Emprunt(l1, a1, aujourdhui.minusDays(10), null));
            empruntRepository.save(new Emprunt(l3, a2, aujourdhui.minusDays(5), null));
            empruntRepository.save(new Emprunt(l2, a1, aujourdhui.minusDays(20), aujourdhui.minusDays(8))); // rendu
        };
    }
}