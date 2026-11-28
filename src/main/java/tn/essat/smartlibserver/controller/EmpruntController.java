package tn.essat.smartlibserver.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.essat.smartlibserver.dto.EmpruntRequest;
import tn.essat.smartlibserver.entity.Emprunt;
import tn.essat.smartlibserver.service.EmpruntService;

@RestController
@RequestMapping("/api/emprunts")
public class EmpruntController {

    private final EmpruntService empruntService;

    public EmpruntController(EmpruntService empruntService) {
        this.empruntService = empruntService;
    }

    @PostMapping
    public ResponseEntity<Emprunt> emprunter(@Valid @RequestBody EmpruntRequest request) {
        Emprunt emprunt = empruntService.emprunterLivre(request.adherentId(), request.livreId());
        return ResponseEntity.status(HttpStatus.CREATED).body(emprunt);
    }

    @PutMapping("/{id}/retour")
    public Emprunt retourner(@PathVariable Long id) {
        return empruntService.retournerLivre(id);
    }
}