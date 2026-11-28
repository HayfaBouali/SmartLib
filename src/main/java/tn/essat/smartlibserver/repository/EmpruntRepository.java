package tn.essat.smartlibserver.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.essat.smartlibserver.entity.Emprunt;

import java.util.List;

public interface EmpruntRepository extends JpaRepository<Emprunt, Long> {

    // Tous les emprunts d'un adhérent (adherent.id = ?)
    List<Emprunt> findByAdherentId(Long adherentId);

    // Nombre d'exemplaires d'un livre actuellement sortis (dateRetour encore nulle)
    long countByLivreIdAndDateRetourIsNull(Long livreId);
    // Vrai si au moins un emprunt (rendu ou non) concerne ce livre
    boolean existsByLivreId(Long livreId);
}