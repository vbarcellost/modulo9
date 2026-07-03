package br.com.ebac.abrigo.repository;

import br.com.ebac.abrigo.domain.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {
}
