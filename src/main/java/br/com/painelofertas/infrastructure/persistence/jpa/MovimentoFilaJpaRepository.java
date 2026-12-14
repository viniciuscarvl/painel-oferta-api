package br.com.painelofertas.infrastructure.persistence.jpa;

import br.com.painelofertas.infrastructure.persistence.entity.MovimentoFilaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface MovimentoFilaJpaRepository extends JpaRepository<MovimentoFilaEntity, Long> {

    Optional<MovimentoFilaEntity> findByCompetenciaAndItemIdAndGeresId(LocalDate competencia, Long itemId,
                                                                        Long geresId);

    @Query("""
            select m from MovimentoFilaEntity m
            where (cast(:competencia as LocalDate) is null or m.competencia = :competencia)
              and (:geresId is null or m.geresId = :geresId)
              and (:itemId is null or m.itemId = :itemId)
            order by m.competencia desc, m.itemId, m.geresId
            """)
    List<MovimentoFilaEntity> pesquisar(@Param("competencia") LocalDate competencia,
                                        @Param("geresId") Long geresId, @Param("itemId") Long itemId);
}
