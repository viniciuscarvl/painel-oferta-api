package br.com.painelofertas.infrastructure.persistence.jpa;

import br.com.painelofertas.infrastructure.persistence.entity.OfertaVagasEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface OfertaVagasJpaRepository extends JpaRepository<OfertaVagasEntity, Long> {

    boolean existsByCompetenciaAndItemIdAndUnidadeId(LocalDate competencia, Long itemId, Long unidadeId);

    @EntityGraph(attributePaths = "cotas")
    Optional<OfertaVagasEntity> findWithCotasById(Long id);

    @EntityGraph(attributePaths = "cotas")
    @Query("""
            select distinct o from OfertaVagasEntity o
            where (cast(:competencia as LocalDate) is null or o.competencia = :competencia)
              and (:itemId is null or o.itemId = :itemId)
              and (:unidadeId is null or o.unidadeId = :unidadeId)
            order by o.competencia desc, o.id
            """)
    List<OfertaVagasEntity> pesquisar(@Param("competencia") LocalDate competencia, @Param("itemId") Long itemId,
                                      @Param("unidadeId") Long unidadeId);
}
