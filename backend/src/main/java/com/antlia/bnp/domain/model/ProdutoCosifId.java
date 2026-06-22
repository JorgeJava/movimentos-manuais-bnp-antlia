package com.antlia.bnp.domain.model;

import java.io.Serializable;
import java.util.Objects;

public class ProdutoCosifId implements Serializable {

    private String codProduto;
    private String codCosif;

    public ProdutoCosifId() {
    }

    public ProdutoCosifId(String codProduto, String codCosif) {
        this.codProduto = codProduto;
        this.codCosif = codCosif;
    }

    public String getCodProduto() {
        return codProduto;
    }

    public void setCodProduto(String codProduto) {
        this.codProduto = codProduto;
    }

    public String getCodCosif() {
        return codCosif;
    }

    public void setCodCosif(String codCosif) {
        this.codCosif = codCosif;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ProdutoCosifId that)) {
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
