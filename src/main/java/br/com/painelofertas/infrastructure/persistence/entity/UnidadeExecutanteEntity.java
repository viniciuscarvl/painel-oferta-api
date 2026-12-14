package br.com.painelofertas.infrastructure.persistence.entity;

import br.com.painelofertas.domain.unidade.NivelUnidade;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "unidade_executante")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UnidadeExecutanteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(nullable = false, unique = true, length = 7, columnDefinition = "char(7)")
    private String cnes;

    @Column(nullable = false, length = 150)
    private String nome;

    @Column(nullable = false, length = 100)
    private String municipio;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private NivelUnidade nivel;

    @Column(name = "geres_id", nullable = false)
    private Long geresId;

    @Column(nullable = false)
    private boolean ativo;
}
