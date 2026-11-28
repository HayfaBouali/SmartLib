package tn.essat.smartlibserver.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.essat.smartlibserver.entity.Livre;

import java.util.List;

public interface LivreRepository extends JpaRepository<Livre, Long> {

    // Recherche par mot-clé dans le titre OU l'auteur, sans tenir compte de la casse
    List<Livre> findByTitreContainingIgnoreCaseOrAuteurContainingIgnoreCase(String titre, String auteur);

    // Pour refuser un ISBN déjà utilisé
    boolean existsByIsbn(String isbn);
}