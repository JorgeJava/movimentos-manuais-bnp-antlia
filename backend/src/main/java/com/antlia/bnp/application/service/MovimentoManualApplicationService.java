package com.antlia.bnp.application.service;

import com.antlia.bnp.application.dto.MovimentoManualRequest;
import com.antlia.bnp.application.dto.MovimentoManualResponse;
import com.antlia.bnp.domain.model.MovimentoManual;
import com.antlia.bnp.domain.repository.MovimentoManualRepository;
import com.antlia.bnp.domain.repository.ProdutoRepository;
import com.antlia.bnp.domain.service.MovimentoManualDomainService;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class MovimentoManualApplicationService {

    private final MovimentoManualRepository movimentoManualRepository;
    private final MovimentoManualDomainService movimentoManualDomainService;
    private final ProdutoRepository produtoRepository;

    public MovimentoManualApplicationService(MovimentoManualRepository movimentoManualRepository,
                                             MovimentoManualDomainService movimentoManualDomainService,
                                             ProdutoRepository produtoRepository) {
        this.movimentoManualRepository = movimentoManualRepository;
        this.movimentoManualDomainService = movimentoManualDomainService;
        this.produtoRepository = produtoRepository;
    }

    public List<MovimentoManualResponse> listarPorMesAno(Integer mes, Integer ano) {
        return movimentoManualRepository.findByDatMesAndDatAnoOrderByNumLancamentoAsc(mes, ano).stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public MovimentoManualResponse incluir(MovimentoManualRequest request) {
        MovimentoManual movimento = movimentoManualDomainService.incluirMovimento(
                request.mes(),
                request.ano(),
                request.codProduto(),
                request.codCosif(),
                request.desDescricao(),
                request.valValor()
        );
        return toResponse(movimento);
    }

    public Long obterProximoNumeroLancamento(Integer mes, Integer ano) {
        return movimentoManualDomainService.calcularProximoNumeroLancamento(mes, ano);
    }

    private MovimentoManualResponse toResponse(MovimentoManual movimento) {
        String desProduto = produtoRepository.findById(movimento.getCodProduto())
                .map(p -> p.getDesProduto())
                .orElse("");

        return new MovimentoManualResponse(
                movimento.getDatMes(),
                movimento.getDatAno(),
                movimento.getCodProduto(),
                desProduto,
                movimento.getNumLancamento(),
                formatarNumeroLancamento(movimento.getNumLancamento()),
                movimento.getDesDescricao(),
                movimento.getValValor(),
                movimento.getDatMovimento(),
                movimento.getCodUsuario()
        );
    }

    private String formatarNumeroLancamento(Long numLancamento) {
        return String.format("%03d", numLancamento);
    }
}
