package br.com.ebac.abrigo.dto;

public record ResgatesPorFuncionarioResponse(
        Long funcionarioId,
        String funcionarioNome,
        Long quantidadeAnimais
) {
}
