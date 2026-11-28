package tn.essat.smartlibserver.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.essat.smartlibserver.entity.Adherent;

public interface AdherentRepository extends JpaRepository<Adherent, Long> {

    // Pour refuser un email déjà utilisé
    boolean existsByEmail(String email);
}