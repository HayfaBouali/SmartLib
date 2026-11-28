package tn.essat.smartlibserver.dto;

import jakarta.validation.constraints.NotNull;

public record EmpruntRequest(
        @NotNull Long adherentId,
        @NotNull Long livreId) {
}