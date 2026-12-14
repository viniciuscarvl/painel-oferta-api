package br.com.painelofertas.infrastructure.persistence.adapter;

import br.com.painelofertas.domain.fila.MovimentoFila;
import br.com.painelofertas.domain.fila.MovimentoFilaRepository;
import br.com.painelofertas.infrastructure.persistence.jpa.MovimentoFilaJpaRepository;
import br.com.painelofertas.infrastructure.persistence.mapper.CompetenciaMapper;
import br.com.painelofertas.infrastructure.persistence.mapper.OfertaMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.time.YearMonth;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class MovimentoFilaRepositoryAdapter implements MovimentoFilaRepository {

    private final MovimentoFilaJpaRepository jpa;

    @Override
    public MovimentoFila salvar(MovimentoFila movimento) {
        return OfertaMapper.paraDominio(jpa.save(OfertaMapper.paraEntidade(movimento)));
    }

    @Override
    public Optional<MovimentoFila> buscar(YearMonth competencia, Long itemId, Long geresId) {
        return jpa.findByCompetenciaAndItemIdAndGeresId(CompetenciaMapper.paraData(competencia), itemId, geresId)
                .map(OfertaMapper::paraDominio);
    }

    @Override
    public List<MovimentoFila> listar(YearMonth competencia, Long geresId, Long itemId) {
        return jpa.pesquisar(CompetenciaMapper.paraData(competencia), geresId, itemId).stream()
                .map(OfertaMapper::paraDominio)
                .toList();
    }
}
