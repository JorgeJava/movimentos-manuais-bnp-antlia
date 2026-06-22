package com.antlia.bnp.domain.model;

import java.io.Serializable;
import java.util.Objects;

public class MovimentoManualId implements Serializable {

    private Integer datMes;
    private Integer datAno;
    private Long numLancamento;
    private String codProduto;
    private String codCosif;

    public MovimentoManualId() {
    }

    public MovimentoManualId(Integer datMes, Integer datAno, Long numLancamento,
                             String codProduto, String codCosif) {
        this.datMes = datMes;
        this.datAno = datAno;
        this.numLancamento = numLancamento;
        this.codProduto = codProduto;
        this.codCosif = codCosif;
    }

    public Integer getDatMes() {
        return datMes;
    }

    public void setDatMes(Integer datMes) {
        this.datMes = datMes;
    }

    public Integer getDatAno() {
        return datAno;
    }

    public void setDatAno(Integer datAno) {
        this.datAno = datAno;
    }

    public Long getNumLancamento() {
        return numLancamento;
    }

    public void setNumLancamento(Long numLancamento) {
        this.numLancamento = numLancamento;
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
        if (!(o instanceof MovimentoManualId that)) {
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
