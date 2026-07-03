package br.com.ebac.abrigo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record FuncionarioRequest(
        @NotBlank String nome,
        @NotBlank @Email String email
) {
}
