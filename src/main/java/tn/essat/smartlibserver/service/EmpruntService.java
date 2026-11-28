package tn.essat.smartlibserver.service;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.essat.smartlibserver.entity.Adherent;
import tn.essat.smartlibserver.entity.Emprunt;
import tn.essat.smartlibserver.entity.Livre;
import tn.essat.smartlibserver.exception.BusinessException;
import tn.essat.smartlibserver.exception.ResourceNotFoundException;
import tn.essat.smartlibserver.repository.AdherentRepository;
import tn.essat.smartlibserver.repository.EmpruntRepository;
import tn.essat.smartlibserver.repository.LivreRepository;

import java.time.LocalDate;
import java.util.List;

@Service
public class EmpruntService {

    private final EmpruntRepository empruntRepository;
    private final LivreRepository livreRepository;
    private final AdherentRepository adherentRepository;

    public EmpruntService(EmpruntRepository empruntRepository,
                          LivreRepository livreRepository,
                          AdherentRepository adherentRepository) {
        this.empruntRepository = empruntRepository;
        this.livreRepository = livreRepository;
        this.adherentRepository = adherentRepository;
    }

    @Tool(name = "emprunter_livre", description = "Enregistre l'emprunt d'un livre par un adherent")
    @Transactional
    public Emprunt emprunterLivre(
            @ToolParam(description = "Identifiant de l'adherent") Long adherentId,
            @ToolParam(description = "Identifiant du livre") Long livreId) {
        Adherent adherent = adherentRepository.findById(adherentId)
                .orElseThrow(() -> new ResourceNotFoundException("Adhérent introuvable : id = " + adherentId));
        Livre livre = livreRepository.findById(livreId)
                .orElseThrow(() -> new ResourceNotFoundException("Livre introuvable : id = " + livreId));

        long dejaSortis = empruntRepository.countByLivreIdAndDateRetourIsNull(livreId);
        if (dejaSortis >= livre.getNbExemplaires()) {
            throw new BusinessException("Aucun exemplaire disponible pour le livre : " + livre.getTitre());
        }

        return empruntRepository.save(new Emprunt(livre, adherent, LocalDate.now(), null));
    }

    @Tool(name = "retourner_livre", description = "Enregistre le retour d'un livre emprunté")
    @Transactional
    public Emprunt retournerLivre(
            @ToolParam(description = "Identifiant de l'emprunt à clôturer") Long empruntId) {
        Emprunt emprunt = empruntRepository.findById(empruntId)
                .orElseThrow(() -> new ResourceNotFoundException("Emprunt introuvable : id = " + empruntId));

        if (emprunt.getDateRetour() != null) {
            throw new BusinessException("Ce livre a déjà été rendu (emprunt " + empruntId + ")");
        }

        emprunt.setDateRetour(LocalDate.now());
        return empruntRepository.save(emprunt);
    }

    @Tool(name = "get_emprunts_adherent", description = "Retourne tous les emprunts d'un adhérent")
    public List<Emprunt> getEmpruntsAdherent(
            @ToolParam(description = "Identifiant de l'adhérent") Long adherentId) {
        if (!adherentRepository.existsById(adherentId)) {
            throw new ResourceNotFoundException("Adhérent introuvable : id = " + adherentId);
        }
        return empruntRepository.findByAdherentId(adherentId);
    }
}