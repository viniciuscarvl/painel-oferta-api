package br.com.painelofertas.infrastructure.persistence.jpa;

import br.com.painelofertas.infrastructure.persistence.entity.RemanejamentoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface RemanejamentoJpaRepository extends JpaRepository<RemanejamentoEntity, Long> {

    @Query("""
            select r from RemanejamentoEntity r
            where (:ofertaId is null or r.ofertaId = :ofertaId)
              and (cast(:competencia as LocalDate) is null or r.ofertaId in (
                    select o.id from OfertaVagasEntity o where o.competencia = :competencia))
            order by r.dataHora desc
            """)
    List<RemanejamentoEntity> pesquisar(@Param("competencia") LocalDate competencia,
                                        @Param("ofertaId") Long ofertaId);
}
