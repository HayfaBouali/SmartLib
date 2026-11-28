package tn.essat.smartlibserver.service;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;
import tn.essat.smartlibserver.entity.Adherent;
import tn.essat.smartlibserver.exception.BusinessException;
import tn.essat.smartlibserver.repository.AdherentRepository;

import java.util.List;

@Service
public class AdherentService {

    private final AdherentRepository adherentRepository;

    public AdherentService(AdherentRepository adherentRepository) {
        this.adherentRepository = adherentRepository;
    }

    @Tool(name = "get_all_adherents", description = "Retourne la liste de tous les adhérents de la bibliothèque")
    public List<Adherent> getAllAdherents() {
        return adherentRepository.findAll();
    }

    @Tool(name = "add_adherent", description = "Inscrit un nouvel adhérent à la bibliothèque")
    public Adherent addAdherent(
            @ToolParam(description = "Nom de famille de l'adhérent") String nom,
            @ToolParam(description = "Prénom de l'adhérent") String prenom,
            @ToolParam(description = "Adresse email de l'adhérent (unique)") String email) {
        if (nom == null || nom.isBlank() || prenom == null || prenom.isBlank()) {
            throw new BusinessException("Le nom et le prénom sont obligatoires");
        }
        if (email == null || email.isBlank()) {
            throw new BusinessException("L'email est obligatoire");
        }
        if (adherentRepository.existsByEmail(email)) {
            throw new BusinessException("Un adhérent avec l'email " + email + " existe déjà");
        }
        return adherentRepository.save(new Adherent(nom, prenom, email));
    }
}