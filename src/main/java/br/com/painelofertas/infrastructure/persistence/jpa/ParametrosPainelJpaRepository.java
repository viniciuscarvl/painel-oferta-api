package br.com.painelofertas.infrastructure.persistence.jpa;

import br.com.painelofertas.infrastructure.persistence.entity.ParametrosPainelEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParametrosPainelJpaRepository extends JpaRepository<ParametrosPainelEntity, Short> {
}
