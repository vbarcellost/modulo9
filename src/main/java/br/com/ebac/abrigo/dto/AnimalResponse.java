package br.com.ebac.abrigo.dto;

import br.com.ebac.abrigo.domain.Animal;
import br.com.ebac.abrigo.domain.Cachorro;
import br.com.ebac.abrigo.domain.Gato;

import java.time.LocalDate;

public record AnimalResponse(
        Long id,
        String tipo,
        String nome,
        String raca,
        Integer idade,
        LocalDate dataResgate,
        Long funcionarioId,
        String funcionarioNome,
        String porte,
        Boolean fivFelvNegativo
) {

    public static AnimalResponse from(Animal animal) {
        String tipo = animal instanceof Gato ? "GATO" : "CACHORRO";
        String porte = animal instanceof Cachorro cachorro ? cachorro.getPorte() : null;
        Boolean fivFelvNegativo = animal instanceof Gato gato ? gato.getFivFelvNegativo() : null;

        return new AnimalResponse(
                animal.getId(),
                tipo,
                animal.getNome(),
                animal.getRaca(),
                animal.getIdade(),
                animal.getDataResgate(),
                animal.getFuncionarioResponsavel().getId(),
                animal.getFuncionarioResponsavel().getNome(),
                porte,
                fivFelvNegativo
        );
    }
}
