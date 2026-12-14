package br.com.painelofertas.infrastructure.persistence.adapter;

import br.com.painelofertas.domain.painel.ParametrosPainel;
import br.com.painelofertas.domain.painel.ParametrosPainelRepository;
import br.com.painelofertas.infrastructure.persistence.entity.ParametrosPainelEntity;
import br.com.painelofertas.infrastructure.persistence.jpa.ParametrosPainelJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;

@Repository
@RequiredArgsConstructor
public class ParametrosPainelRepositoryAdapter implements ParametrosPainelRepository {

    private final ParametrosPainelJpaRepository jpa;

    @Override
    public ParametrosPainel obter() {
        return jpa.findById(ParametrosPainelEntity.ID_UNICO)
                .map(ParametrosPainelRepositoryAdapter::paraDominio)
                .orElseGet(ParametrosPainel::padrao);
    }

    @Override
    public ParametrosPainel salvar(ParametrosPainel parametros) {
        ParametrosPainelEntity entidade = new ParametrosPainelEntity(ParametrosPainelEntity.ID_UNICO,
                decimal(parametros.ocupacaoMinima()), decimal(parametros.coberturaMaximaEquilibrio()),
                decimal(parametros.coberturaMinimaRiscoVazio()), decimal(parametros.pesoInsuficienciaOferta()),
                decimal(parametros.limiteVerde()), decimal(parametros.limiteAmarelo()),
                decimal(parametros.limiteLaranja()));
        return paraDominio(jpa.save(entidade));
    }

    private static ParametrosPainel paraDominio(ParametrosPainelEntity entidade) {
        return new ParametrosPainel(entidade.getOcupacaoMinima().doubleValue(),
                entidade.getCoberturaMaximaEquilibrio().doubleValue(),
                entidade.getCoberturaMinimaRiscoVazio().doubleValue(),
                entidade.getPesoInsuficienciaOferta().doubleValue(), entidade.getLimiteVerde().doubleValue(),
                entidade.getLimiteAmarelo().doubleValue(), entidade.getLimiteLaranja().doubleValue());
    }

    private static BigDecimal decimal(double valor) {
        return BigDecimal.valueOf(valor);
    }
}
