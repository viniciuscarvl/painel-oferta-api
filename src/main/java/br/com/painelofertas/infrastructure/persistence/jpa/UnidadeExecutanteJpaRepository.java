package br.com.painelofertas.infrastructure.persistence.jpa;

import br.com.painelofertas.infrastructure.persistence.entity.UnidadeExecutanteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface UnidadeExecutanteJpaRepository extends JpaRepository<UnidadeExecutanteEntity, Long> {

    boolean existsByCnes(String cnes);

    boolean existsByCnesAndIdNot(String cnes, Long id);

    @Query("""
            select u from UnidadeExecutanteEntity u
            where (:padrao is null or lower(u.nome) like :padrao or u.cnes like :padrao
                   or lower(u.municipio) like :padrao)
              and (:ativo is null or u.ativo = :ativo)
              and (:geresId is null or u.geresId = :geresId)
            order by u.nome
            """)
    List<UnidadeExecutanteEntity> pesquisar(@Param("padrao") String padrao, @Param("ativo") Boolean ativo,
                                            @Param("geresId") Long geresId);
}
