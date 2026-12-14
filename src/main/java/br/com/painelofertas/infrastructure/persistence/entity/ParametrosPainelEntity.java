package br.com.painelofertas.infrastructure.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/** Linha única (id = 1) com os parâmetros vigentes do painel. */
@Entity
@Table(name = "parametros_painel")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ParametrosPainelEntity {

    public static final short ID_UNICO = 1;

    @Id
    private Short id;

    @Column(name = "ocupacao_minima", nullable = false)
    private BigDecimal ocupacaoMinima;

    @Column(name = "cobertura_maxima_equilibrio", nullable = false)
    private BigDecimal coberturaMaximaEquilibrio;

    @Column(name = "cobertura_minima_risco_vazio", nullable = false)
    private BigDecimal coberturaMinimaRiscoVazio;

    @Column(name = "peso_insuficiencia_oferta", nullable = false)
    private BigDecimal pesoInsuficienciaOferta;

    @Column(name = "limite_verde", nullable = false)
    private BigDecimal limiteVerde;

    @Column(name = "limite_amarelo", nullable = false)
    private BigDecimal limiteAmarelo;

    @Column(name = "limite_laranja", nullable = false)
    private BigDecimal limiteLaranja;
}
