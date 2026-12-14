package br.com.painelofertas.infrastructure.persistence.jpa;

import br.com.painelofertas.infrastructure.persistence.entity.GeresEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface GeresJpaRepository extends JpaRepository<GeresEntity, Long> {

    boolean existsByNumero(Integer numero);

    boolean existsByNumeroAndIdNot(Integer numero, Long id);

    @Query("""
            select g from GeresEntity g
            where (:padrao is null or lower(g.nome) like :padrao or lower(g.municipioSede) like :padrao)
              and (:ativo is null or g.ativo = :ativo)
            order by g.numero
            """)
    List<GeresEntity> pesquisar(@Param("padrao") String padrao, @Param("ativo") Boolean ativo);
}
