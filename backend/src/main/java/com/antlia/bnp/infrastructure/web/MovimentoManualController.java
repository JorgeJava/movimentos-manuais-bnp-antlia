package com.antlia.bnp.infrastructure.web;

import com.antlia.bnp.application.dto.MovimentoManualRequest;
import com.antlia.bnp.application.dto.MovimentoManualResponse;
import com.antlia.bnp.application.service.MovimentoManualApplicationService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/movimentos")
@Validated
public class MovimentoManualController {

    private final MovimentoManualApplicationService movimentoManualApplicationService;

    public MovimentoManualController(MovimentoManualApplicationService movimentoManualApplicationService) {
        this.movimentoManualApplicationService = movimentoManualApplicationService;
    }

    @GetMapping
    public List<MovimentoManualResponse> listar(
            @RequestParam @NotNull @Min(1) @Max(12) Integer mes,
            @RequestParam @NotNull @Min(1900) @Max(2100) Integer ano) {
        return movimentoManualApplicationService.listarPorMesAno(mes, ano);
    }

    @GetMapping("/proximo-lancamento")
    public Long proximoLancamento(
            @RequestParam @NotNull @Min(1) @Max(12) Integer mes,
            @RequestParam @NotNull @Min(1900) @Max(2100) Integer ano) {
        return movimentoManualApplicationService.obterProximoNumeroLancamento(mes, ano);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MovimentoManualResponse incluir(@Valid @RequestBody MovimentoManualRequest request) {
        return movimentoManualApplicationService.incluir(request);
    }
}
