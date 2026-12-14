package br.com.painelofertas.infrastructure.persistence.jpa;

import br.com.painelofertas.infrastructure.persistence.entity.ItemAgendamentoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ItemAgendamentoJpaRepository extends JpaRepository<ItemAgendamentoEntity, Long> {

    boolean existsByCodigoIgnoreCase(String codigo);

    boolean existsByCodigoIgnoreCaseAndIdNot(String codigo, Long id);

    @Query("""
            select i from ItemAgendamentoEntity i
            where (:padrao is null or lower(i.codigo) like :padrao or lower(i.nome) like :padrao)
              and (:ativo is null or i.ativo = :ativo)
            order by i.nome
            """)
    List<ItemAgendamentoEntity> pesquisar(@Param("padrao") String padrao, @Param("ativo") Boolean ativo);
}
