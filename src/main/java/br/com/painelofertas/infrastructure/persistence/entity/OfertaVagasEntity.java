package br.com.painelofertas.infrastructure.persistence.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "oferta_vagas")
@Getter
@Setter
@NoArgsConstructor
public class OfertaVagasEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate competencia;

    @Column(name = "item_id", nullable = false)
    private Long itemId;

    @Column(name = "unidade_id", nullable = false)
    private Long unidadeId;

    @OneToMany(mappedBy = "oferta", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("geresId")
    private List<CotaGeresEntity> cotas = new ArrayList<>();

    public void adicionarCota(CotaGeresEntity cota) {
        cota.setOferta(this);
        cotas.add(cota);
    }
}
