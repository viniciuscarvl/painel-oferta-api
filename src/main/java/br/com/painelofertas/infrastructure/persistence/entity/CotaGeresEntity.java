package br.com.painelofertas.infrastructure.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "cota_geres")
@Getter
@Setter
@NoArgsConstructor
public class CotaGeresEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "oferta_id", nullable = false)
    private OfertaVagasEntity oferta;

    @Column(name = "geres_id", nullable = false)
    private Long geresId;

    @Column(name = "vagas_ofertadas", nullable = false)
    private int vagasOfertadas;

    @Column(name = "vagas_ocupadas", nullable = false)
    private int vagasOcupadas;

    @Column(name = "atendimentos_realizados", nullable = false)
    private int atendimentosRealizados;

    @Column(nullable = false)
    private int faltas;
}
