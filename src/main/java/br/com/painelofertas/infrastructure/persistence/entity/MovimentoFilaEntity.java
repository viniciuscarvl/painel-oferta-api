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

import java.time.LocalDate;

@Entity
@Table(name = "movimento_fila")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MovimentoFilaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate competencia;

    @Column(name = "item_id", nullable = false)
    private Long itemId;

    @Column(name = "geres_id", nullable = false)
    private Long geresId;

    @Column(name = "fila_atual", nullable = false)
    private int filaAtual;

    @Column(nullable = false)
    private int entradas;

    @Column(nullable = false)
    private int saidas;
}
