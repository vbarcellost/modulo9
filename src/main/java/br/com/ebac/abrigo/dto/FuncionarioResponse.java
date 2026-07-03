package br.com.ebac.abrigo.dto;

import br.com.ebac.abrigo.domain.Funcionario;

public record FuncionarioResponse(
        Long id,
        String nome,
        String email
) {

    public static FuncionarioResponse from(Funcionario funcionario) {
        return new FuncionarioResponse(funcionario.getId(), funcionario.getNome(), funcionario.getEmail());
    }
}
