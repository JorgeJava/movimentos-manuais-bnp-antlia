package com.antlia.bnp.application.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record MovimentoManualResponse(
        Integer mes,
        Integer ano,
        String codProduto,
        String desProduto,
        Long numLancamento,
        String numLancamentoFormatado,
        String desDescricao,
        BigDecimal valValor,
        LocalDateTime datMovimento,
        String codUsuario
) {
}
