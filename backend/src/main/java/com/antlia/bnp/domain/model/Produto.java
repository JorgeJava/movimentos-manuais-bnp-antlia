package com.antlia.bnp.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.Objects;

@Entity
@Table(name = "PRODUTO")
public class Produto {

    @Id
    @Column(name = "COD_PRODUTO", length = 4, nullable = false)
    private String codProduto;

    @Column(name = "DES_PRODUTO", length = 30)
    private String desProduto;

    @Column(name = "STA_STATUS", length = 1)
    private String staStatus;

    protected Produto() {
    }

    public Produto(String codProduto, String desProduto, String staStatus) {
        this.codProduto = codProduto;
        this.desProduto = desProduto;
        this.staStatus = staStatus;
    }

    public String getCodProduto() {
        return codProduto;
    }

    public String getDesProduto() {
        return desProduto;
    }

    public String getStaStatus() {
        return staStatus;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Produto produto)) {
            return false;
        }
        return Objects.equals(codProduto, produto.codProduto);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codProduto);
    }
}
