package com.antlia.bnp.application.dto;

public record ProdutoCosifResponse(
        String codProduto,
        String codCosif,
        String codClassificacao,
        String descricaoExibicao
) {
}
