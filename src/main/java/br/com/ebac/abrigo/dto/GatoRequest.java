package br.com.ebac.abrigo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.PositiveOrZero;

import java.time.LocalDate;

public record GatoRequest(
        @NotBlank String nome,
        @NotBlank String raca,
        @NotNull @PositiveOrZero Integer idade,
        @NotNull @PastOrPresent LocalDate dataResgate,
        @NotNull Long funcionarioId,
        @NotNull Boolean fivFelvNegativo
) {
}
