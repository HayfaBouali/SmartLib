package tn.essat.smartlibserver.service;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;
import tn.essat.smartlibserver.entity.Livre;
import tn.essat.smartlibserver.exception.BusinessException;
import tn.essat.smartlibserver.exception.ResourceNotFoundException;
import tn.essat.smartlibserver.repository.EmpruntRepository;
import tn.essat.smartlibserver.repository.LivreRepository;

import java.util.List;

@Service
public class LivreService {

    private final LivreRepository livreRepository;
    private final EmpruntRepository empruntRepository;

    public LivreService(LivreRepository livreRepository, EmpruntRepository empruntRepository) {
        this.livreRepository = livreRepository;
        this.empruntRepository = empruntRepository;
    }

    @Tool(name = "get_all_livres", description = "Retourne la liste de tous les livres du catalogue")
    public List<Livre> getAllLivres() {
        return livreRepository.findAll();
    }

    @Tool(name = "get_livre_by_id", description = "Retourne un livre à partir de son identifiant")
    public Livre getLivreById(
            @ToolParam(description = "Identifiant du livre") Long id) {
        return livreRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Livre introuvable : id = " + id));
    }

    @Tool(name = "search_livres", description = "Recherche des livres par mot-clé dans le titre ou l'auteur")
    public List<Livre> searchLivres(
            @ToolParam(description = "Mot-clé à chercher dans le titre ou l'auteur") String keyword) {
        return livreRepository
                .findByTitreContainingIgnoreCaseOrAuteurContainingIgnoreCase(keyword, keyword);
    }

    @Tool(name = "add_livre", description = "Ajoute un nouveau livre au catalogue")
    public Livre addLivre(
            @ToolParam(description = "ISBN du livre (unique)") String isbn,
            @ToolParam(description = "Titre du livre") String titre,
            @ToolParam(description = "Auteur du livre") String auteur,
            @ToolParam(description = "Nombre d'exemplaires disponibles") int nbExemplaires,
            @ToolParam(description = "Catégorie du livre", required = false) String categorie) {
        if (isbn == null || isbn.isBlank()) {
            throw new BusinessException("L'isbn est obligatoire");
        }
        if (titre == null || titre.isBlank()) {
            throw new BusinessException("Le titre est obligatoire");
        }
        if (auteur == null || auteur.isBlank()) {
            throw new BusinessException("L'auteur est obligatoire");
        }
        if (nbExemplaires < 0) {
            throw new BusinessException("Le nombre d'exemplaires ne peut pas être négatif");
        }
        if (livreRepository.existsByIsbn(isbn)) {
            throw new BusinessException("Un livre avec l'isbn " + isbn + " existe déjà");
        }
        return livreRepository.save(new Livre(isbn, titre, auteur, categorie, nbExemplaires));
    }

    @Tool(name = "delete_livre", description = "Supprime un livre du catalogue à partir de son identifiant")
    public String deleteLivre(
            @ToolParam(description = "Identifiant du livre à supprimer") Long id) {
        Livre livre = getLivreById(id); // lève le 404 si inconnu
        if (empruntRepository.existsByLivreId(id)) {
            throw new BusinessException("Impossible de supprimer : ce livre a des emprunts associés");
        }
        livreRepository.delete(livre);
        return "Livre supprimé : " + livre.getTitre();
    }
}