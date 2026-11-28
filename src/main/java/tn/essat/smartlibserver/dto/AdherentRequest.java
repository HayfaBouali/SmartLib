package tn.essat.smartlibserver.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record AdherentRequest(
        @NotBlank String nom,
        @NotBlank String prenom,
        @NotBlank @Email String email) {
}