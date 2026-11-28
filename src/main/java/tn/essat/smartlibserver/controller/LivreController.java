package tn.essat.smartlibserver.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.essat.smartlibserver.dto.LivreRequest;
import tn.essat.smartlibserver.entity.Livre;
import tn.essat.smartlibserver.service.LivreService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/livres")
public class LivreController {

    private final LivreService livreService;

    public LivreController(LivreService livreService) {
        this.livreService = livreService;
    }

    // GET /api/livres  ou  GET /api/livres?q=mot
    @GetMapping
    public List<Livre> getAll(@RequestParam(required = false) String q) {
        if (q != null && !q.isBlank()) {
            return livreService.searchLivres(q);
        }
        return livreService.getAllLivres();
    }

    @GetMapping("/{id}")
    public Livre getById(@PathVariable Long id) {
        return livreService.getLivreById(id);
    }

    @PostMapping
    public ResponseEntity<Livre> add(@Valid @RequestBody LivreRequest request) {
        Livre livre = livreService.addLivre(
                request.isbn(), request.titre(), request.auteur(),
                request.nbExemplaires(), request.categorie());
        return ResponseEntity.status(HttpStatus.CREATED).body(livre);
    }

    @DeleteMapping("/{id}")
    public Map<String, String> delete(@PathVariable Long id) {
        return Map.of("message", livreService.deleteLivre(id));
    }
}