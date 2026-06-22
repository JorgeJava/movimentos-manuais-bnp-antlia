package com.antlia.bnp.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.util.Objects;

@Entity
@Table(name = "PRODUTO_COSIF")
@IdClass(ProdutoCosifId.class)
public class ProdutoCosif {

    @Id
    @Column(name = "COD_PRODUTO", length = 4, nullable = false)
    private String codProduto;

    @Id
    @Column(name = "COD_COSIF", length = 11, nullable = false)
    private String codCosif;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "COD_PRODUTO", insertable = false, updatable = false)
    private Produto produto;

    @Column(name = "COD_CLASSIFICACAO", length = 6)
    private String codClassificacao;

    @Column(name = "STA_STATUS", length = 1)
    private String staStatus;

    protected ProdutoCosif() {
    }

    public String getCodProduto() {
        return codProduto;
    }

    public String getCodCosif() {
        return codCosif;
    }

    public Produto getProduto() {
        return produto;
    }

    public String getCodClassificacao() {
        return codClassificacao;
    }

    public String getStaStatus() {
        return staStatus;
    }

    public String getDescricaoExibicao() {
        return codCosif + " - (" + codClassificacao + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProdutoCosif that)) {
            return false;
        }
        return Objects.equals(codProduto, that.codProduto)
                && Objects.equals(codCosif, that.codCosif);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codProduto, codCosif);
    }
}
