package br.com.ebac.abrigo.repository;

import br.com.ebac.abrigo.domain.Gato;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GatoRepository extends JpaRepository<Gato, Long> {
}
