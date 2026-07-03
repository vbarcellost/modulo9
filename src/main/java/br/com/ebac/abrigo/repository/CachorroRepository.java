package br.com.ebac.abrigo.repository;

import br.com.ebac.abrigo.domain.Cachorro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CachorroRepository extends JpaRepository<Cachorro, Long> {
}
