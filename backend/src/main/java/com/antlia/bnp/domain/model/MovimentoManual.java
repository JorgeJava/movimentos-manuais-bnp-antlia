package com.antlia.bnp.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "MOVIMENTO_MANUAL")
@IdClass(MovimentoManualId.class)
public class MovimentoManual {

    @Id
    @Column(name = "DAT_MES", nullable = false)
    private Integer datMes;

    @Id
    @Column(name = "DAT_ANO", nullable = false)
    private Integer datAno;

    @Id
    @Column(name = "NUM_LANCAMENTO", nullable = false)
    private Long numLancamento;

    @Id
    @Column(name = "COD_PRODUTO", length = 4, nullable = false)
    private String codProduto;

    @Id
    @Column(name = "COD_COSIF", length = 11, nullable = false)
    private String codCosif;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(name = "COD_PRODUTO", referencedColumnName = "COD_PRODUTO",
                    insertable = false, updatable = false),
            @JoinColumn(name = "COD_COSIF", referencedColumnName = "COD_COSIF",
                    insertable = false, updatable = false)
    })
    private ProdutoCosif produtoCosif;

    @Column(name = "DES_DESCRICAO", length = 50, nullable = false)
    private String desDescricao;

    @Column(name = "DAT_MOVIMENTO", nullable = false)
    private LocalDateTime datMovimento;

    @Column(name = "COD_USUARIO", length = 15, nullable = false)
    private String codUsuario;

    @Column(name = "VAL_VALOR", precision = 18, scale = 2, nullable = false)
    private BigDecimal valValor;

    protected MovimentoManual() {
    }

    public MovimentoManual(Integer datMes, Integer datAno, Long numLancamento,
                           String codProduto, String codCosif, String desDescricao,
                           LocalDateTime datMovimento, String codUsuario, BigDecimal valValor) {
        this.datMes = datMes;
        this.datAno = datAno;
        this.numLancamento = numLancamento;
        this.codProduto = codProduto;
        this.codCosif = codCosif;
        this.desDescricao = desDescricao;
        this.datMovimento = datMovimento;
        this.codUsuario = codUsuario;
        this.valValor = valValor;
    }

    public Integer getDatMes() {
        return datMes;
    }

    public Integer getDatAno() {
        return datAno;
    }

    public Long getNumLancamento() {
        return numLancamento;
    }

    public String getCodProduto() {
        return codProduto;
    }

    public String getCodCosif() {
        return codCosif;
    }

    public ProdutoCosif getProdutoCosif() {
        return produtoCosif;
    }

    public String getDesDescricao() {
        return desDescricao;
    }

    public LocalDateTime getDatMovimento() {
        return datMovimento;
    }

    public String getCodUsuario() {
        return codUsuario;
    }

    public BigDecimal getValValor() {
        return valValor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MovimentoManual that)) {
            return false;
        }
        return Objects.equals(datMes, that.datMes)
                && Objects.equals(datAno, that.datAno)
                && Objects.equals(numLancamento, that.numLancamento)
                && Objects.equals(codProduto, that.codProduto)
                && Objects.equals(codCosif, that.codCosif);
    }

    @Override
    public int hashCode() {
        return Objects.hash(datMes, datAno, numLancamento, codProduto, codCosif);
    }
}
