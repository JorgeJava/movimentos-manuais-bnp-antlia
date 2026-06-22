package com.antlia.bnp.application.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public record MovimentoManualRequest(
        @NotNull @Min(1) @Max(12) Integer mes,
        @NotNull @Min(1900) @Max(2100) Integer ano,
        @NotBlank @Size(min = 4, max = 4) String codProduto,
        @NotBlank @Size(min = 11, max = 11) String codCosif,
        @NotBlank @Size(max = 50) String desDescricao,
        @NotNull @DecimalMin(value = "0.01") BigDecimal valValor
) {
}
