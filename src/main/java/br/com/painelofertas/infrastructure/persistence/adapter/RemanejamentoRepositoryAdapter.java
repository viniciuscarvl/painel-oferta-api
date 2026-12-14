package br.com.painelofertas.infrastructure.persistence.adapter;

import br.com.painelofertas.domain.oferta.Remanejamento;
import br.com.painelofertas.domain.oferta.RemanejamentoRepository;
import br.com.painelofertas.infrastructure.persistence.jpa.RemanejamentoJpaRepository;
import br.com.painelofertas.infrastructure.persistence.mapper.CompetenciaMapper;
import br.com.painelofertas.infrastructure.persistence.mapper.OfertaMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.time.YearMonth;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class RemanejamentoRepositoryAdapter implements RemanejamentoRepository {

    private final RemanejamentoJpaRepository jpa;

    @Override
    public Remanejamento salvar(Remanejamento remanejamento) {
        return OfertaMapper.paraDominio(jpa.save(OfertaMapper.paraEntidade(remanejamento)));
    }

    @Override
    public List<Remanejamento> listar(YearMonth competencia, Long ofertaId) {
        return jpa.pesquisar(CompetenciaMapper.paraData(competencia), ofertaId).stream()
                .map(OfertaMapper::paraDominio)
                .toList();
    }
}
