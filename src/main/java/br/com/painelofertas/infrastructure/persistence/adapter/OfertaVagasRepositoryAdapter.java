package br.com.painelofertas.infrastructure.persistence.adapter;

import br.com.painelofertas.domain.oferta.OfertaVagas;
import br.com.painelofertas.domain.oferta.OfertaVagasRepository;
import br.com.painelofertas.infrastructure.persistence.entity.OfertaVagasEntity;
import br.com.painelofertas.infrastructure.persistence.jpa.OfertaVagasJpaRepository;
import br.com.painelofertas.infrastructure.persistence.mapper.CompetenciaMapper;
import br.com.painelofertas.infrastructure.persistence.mapper.OfertaMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.time.YearMonth;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class OfertaVagasRepositoryAdapter implements OfertaVagasRepository {

    private final OfertaVagasJpaRepository jpa;

    @Override
    public OfertaVagas salvar(OfertaVagas oferta) {
        OfertaVagasEntity entidade = oferta.getId() == null
                ? new OfertaVagasEntity()
                : jpa.findWithCotasById(oferta.getId()).orElseGet(OfertaVagasEntity::new);
        OfertaMapper.copiar(oferta, entidade);
        return OfertaMapper.paraDominio(jpa.saveAndFlush(entidade));
    }

    @Override
    public Optional<OfertaVagas> buscarPorId(Long id) {
        return jpa.findWithCotasById(id).map(OfertaMapper::paraDominio);
    }

    @Override
    public boolean existe(YearMonth competencia, Long itemId, Long unidadeId) {
        return jpa.existsByCompetenciaAndItemIdAndUnidadeId(CompetenciaMapper.paraData(competencia), itemId,
                unidadeId);
    }

    @Override
    public List<OfertaVagas> listar(YearMonth competencia, Long itemId, Long unidadeId) {
        return jpa.pesquisar(CompetenciaMapper.paraData(competencia), itemId, unidadeId).stream()
                .map(OfertaMapper::paraDominio)
                .toList();
    }

    @Override
    public void excluir(Long id) {
        jpa.deleteById(id);
    }
}
