package tn.essat.smartlibserver.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.essat.smartlibserver.dto.AdherentRequest;
import tn.essat.smartlibserver.entity.Adherent;
import tn.essat.smartlibserver.entity.Emprunt;
import tn.essat.smartlibserver.service.AdherentService;
import tn.essat.smartlibserver.service.EmpruntService;

import java.util.List;

@RestController
@RequestMapping("/api/adherents")
public class AdherentController {

    private final AdherentService adherentService;
    private final EmpruntService empruntService;

    public AdherentController(AdherentService adherentService, EmpruntService empruntService) {
        this.adherentService = adherentService;
        this.empruntService = empruntService;
    }

    @GetMapping
    public List<Adherent> getAll() {
        return adherentService.getAllAdherents();
    }

    @PostMapping
    public ResponseEntity<Adherent> add(@Valid @RequestBody AdherentRequest request) {
        Adherent adherent = adherentService.addAdherent(
                request.nom(), request.prenom(), request.email());
        return ResponseEntity.status(HttpStatus.CREATED).body(adherent);
    }

    // GET /api/adherents/{id}/emprunts
    @GetMapping("/{id}/emprunts")
    public List<Emprunt> getEmprunts(@PathVariable Long id) {
        return empruntService.getEmpruntsAdherent(id);
    }
}