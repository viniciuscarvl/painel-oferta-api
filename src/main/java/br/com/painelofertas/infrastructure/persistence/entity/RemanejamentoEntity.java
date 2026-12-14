package br.com.painelofertas.infrastructure.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "remanejamento")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RemanejamentoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "oferta_id", nullable = false)
    private Long ofertaId;

    @Column(name = "geres_origem_id", nullable = false)
    private Long geresOrigemId;

    @Column(name = "geres_destino_id", nullable = false)
    private Long geresDestinoId;

    @Column(nullable = false)
    private int quantidade;

    @Column(nullable = false, length = 500)
    private String justificativa;

    @Column(name = "usuario_id", nullable = false)
    private Long usuarioId;

    @Column(name = "usuario_nome", nullable = false, length = 150)
    private String usuarioNome;

    @Column(name = "data_hora", nullable = false)
    private LocalDateTime dataHora;
}
