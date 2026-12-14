package br.com.painelofertas.infrastructure.config;

import br.com.painelofertas.application.port.CodificadorSenha;
import br.com.painelofertas.application.port.ConsultaConsolidadaPort;
import br.com.painelofertas.application.port.ContextoUsuario;
import br.com.painelofertas.application.port.GeradorToken;
import br.com.painelofertas.application.port.Transacao;
import br.com.painelofertas.application.usecase.auth.AutenticarUsuarioUseCase;
import br.com.painelofertas.application.usecase.comum.CadastrosAtivos;
import br.com.painelofertas.application.usecase.fila.RegistrarMovimentoFilaUseCase;
import br.com.painelofertas.application.usecase.geres.ManterGeresUseCase;
import br.com.painelofertas.application.usecase.item.ManterItemAgendamentoUseCase;
import br.com.painelofertas.application.usecase.oferta.RegistrarOfertaVagasUseCase;
import br.com.painelofertas.application.usecase.oferta.RegistrarProducaoOfertaUseCase;
import br.com.painelofertas.application.usecase.oferta.RemanejarCotaUseCase;
import br.com.painelofertas.application.usecase.painel.ConsultarDetalhamentoItemUseCase;
import br.com.painelofertas.application.usecase.painel.ConsultarPainelUseCase;
import br.com.painelofertas.application.usecase.parametros.ConfigurarParametrosPainelUseCase;
import br.com.painelofertas.application.usecase.unidade.ManterUnidadeExecutanteUseCase;
import br.com.painelofertas.domain.fila.MovimentoFilaRepository;
import br.com.painelofertas.domain.geres.GeresRepository;
import br.com.painelofertas.domain.item.ItemAgendamentoRepository;
import br.com.painelofertas.domain.oferta.OfertaVagasRepository;
import br.com.painelofertas.domain.oferta.RemanejamentoRepository;
import br.com.painelofertas.domain.painel.CalculadoraIndicadores;
import br.com.painelofertas.domain.painel.ParametrosPainelRepository;
import br.com.painelofertas.domain.unidade.UnidadeExecutanteRepository;
import br.com.painelofertas.domain.usuario.UsuarioRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;

/** Instancia os casos de uso, que não dependem do Spring (decisão D1). */
@Configuration
public class UseCaseConfig {

    @Bean
    Clock relogio() {
        return Clock.systemDefaultZone();
    }

    @Bean
    CalculadoraIndicadores calculadoraIndicadores() {
        return new CalculadoraIndicadores();
    }

    @Bean
    CadastrosAtivos cadastrosAtivos(ItemAgendamentoRepository itens, GeresRepository geres,
                                    UnidadeExecutanteRepository unidades) {
        return new CadastrosAtivos(itens, geres, unidades);
    }

    @Bean
    AutenticarUsuarioUseCase autenticarUsuarioUseCase(UsuarioRepository usuarios, CodificadorSenha codificador,
                                                      GeradorToken geradorToken) {
        return new AutenticarUsuarioUseCase(usuarios, codificador, geradorToken);
    }

    @Bean
    ManterItemAgendamentoUseCase manterItemAgendamentoUseCase(ItemAgendamentoRepository itens) {
        return new ManterItemAgendamentoUseCase(itens);
    }

    @Bean
    ManterGeresUseCase manterGeresUseCase(GeresRepository geres) {
        return new ManterGeresUseCase(geres);
    }

    @Bean
    ManterUnidadeExecutanteUseCase manterUnidadeExecutanteUseCase(UnidadeExecutanteRepository unidades,
                                                                  GeresRepository geres) {
        return new ManterUnidadeExecutanteUseCase(unidades, geres);
    }

    @Bean
    RegistrarOfertaVagasUseCase registrarOfertaVagasUseCase(OfertaVagasRepository ofertas,
                                                            CadastrosAtivos cadastros, Transacao transacao) {
        return new RegistrarOfertaVagasUseCase(ofertas, cadastros, transacao);
    }

    @Bean
    RegistrarProducaoOfertaUseCase registrarProducaoOfertaUseCase(OfertaVagasRepository ofertas,
                                                                  Transacao transacao) {
        return new RegistrarProducaoOfertaUseCase(ofertas, transacao);
    }

    @Bean
    RemanejarCotaUseCase remanejarCotaUseCase(OfertaVagasRepository ofertas, RemanejamentoRepository remanejamentos,
                                              CadastrosAtivos cadastros, ContextoUsuario contextoUsuario,
                                              Transacao transacao, Clock relogio) {
        return new RemanejarCotaUseCase(ofertas, remanejamentos, cadastros, contextoUsuario, transacao, relogio);
    }

    @Bean
    RegistrarMovimentoFilaUseCase registrarMovimentoFilaUseCase(MovimentoFilaRepository movimentos,
                                                                CadastrosAtivos cadastros,
                                                                ContextoUsuario contextoUsuario,
                                                                Transacao transacao) {
        return new RegistrarMovimentoFilaUseCase(movimentos, cadastros, contextoUsuario, transacao);
    }

    @Bean
    ConsultarPainelUseCase consultarPainelUseCase(ConsultaConsolidadaPort consulta, ItemAgendamentoRepository itens,
                                                  ParametrosPainelRepository parametros,
                                                  CalculadoraIndicadores calculadora) {
        return new ConsultarPainelUseCase(consulta, itens, parametros, calculadora);
    }

    @Bean
    ConsultarDetalhamentoItemUseCase consultarDetalhamentoItemUseCase(ConsultaConsolidadaPort consulta,
                                                                      ItemAgendamentoRepository itens,
                                                                      ParametrosPainelRepository parametros,
                                                                      CalculadoraIndicadores calculadora) {
        return new ConsultarDetalhamentoItemUseCase(consulta, itens, parametros, calculadora);
    }

    @Bean
    ConfigurarParametrosPainelUseCase configurarParametrosPainelUseCase(ParametrosPainelRepository parametros) {
        return new ConfigurarParametrosPainelUseCase(parametros);
    }
}
