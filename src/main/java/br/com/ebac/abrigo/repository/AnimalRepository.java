package br.com.ebac.abrigo.repository;

import br.com.ebac.abrigo.domain.Animal;
import br.com.ebac.abrigo.dto.ResgatesPorFuncionarioResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface AnimalRepository extends JpaRepository<Animal, Long> {

    @Query("""
            select new br.com.ebac.abrigo.dto.ResgatesPorFuncionarioResponse(
                funcionario.id,
                funcionario.nome,
                count(animal.id)
            )
            from Animal animal
            join animal.funcionarioResponsavel funcionario
            where animal.dataResgate between :dataInicio and :dataFim
            group by funcionario.id, funcionario.nome
            order by funcionario.nome
            """)
    List<ResgatesPorFuncionarioResponse> contarResgatesPorFuncionario(
            @Param("dataInicio") LocalDate dataInicio,
            @Param("dataFim") LocalDate dataFim
    );
}
