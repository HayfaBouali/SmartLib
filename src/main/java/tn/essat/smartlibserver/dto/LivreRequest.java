package tn.essat.smartlibserver.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record LivreRequest(
        @NotBlank String isbn,
        @NotBlank String titre,
        @NotBlank String auteur,
        @NotNull @Min(0) Integer nbExemplaires,
        String categorie) {
}