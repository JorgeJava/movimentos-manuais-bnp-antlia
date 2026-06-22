package com.antlia.bnp.domain.service;

import com.antlia.bnp.domain.model.MovimentoManual;
import com.antlia.bnp.domain.model.ProdutoCosif;
import com.antlia.bnp.domain.model.ProdutoCosifId;
import com.antlia.bnp.domain.repository.MovimentoManualRepository;
import com.antlia.bnp.domain.repository.ProdutoCosifRepository;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MovimentoManualDomainService {

    public static final String CODIGO_USUARIO_PADRAO = "TESTE";

    private final MovimentoManualRepository movimentoManualRepository;
    private final ProdutoCosifRepository produtoCosifRepository;

    public MovimentoManualDomainService(MovimentoManualRepository movimentoManualRepository,
                                        ProdutoCosifRepository produtoCosifRepository) {
        this.movimentoManualRepository = movimentoManualRepository;
        this.produtoCosifRepository = produtoCosifRepository;
    }

    public Long calcularProximoNumeroLancamento(Integer mes, Integer ano) {
        Long ultimoNumero = movimentoManualRepository.findMaxNumLancamentoByMesAndAno(mes, ano);
        return ultimoNumero + 1;
    }

    @Transactional
    public MovimentoManual incluirMovimento(Integer mes, Integer ano, String codProduto,
                                            String codCosif, String descricao, BigDecimal valor) {
        validarProdutoCosif(codProduto, codCosif);

        Long numLancamento = calcularProximoNumeroLancamento(mes, ano);

        MovimentoManual movimento = new MovimentoManual(
                mes,
                ano,
                numLancamento,
                codProduto,
                codCosif,
                descricao,
                LocalDateTime.now(),
                CODIGO_USUARIO_PADRAO,
                valor
        );

        return movimentoManualRepository.save(movimento);
    }

    private void validarProdutoCosif(String codProduto, String codCosif) {
        ProdutoCosif produtoCosif = produtoCosifRepository
                .findById(new ProdutoCosifId(codProduto, codCosif))
                .orElseThrow(() -> new IllegalArgumentException(
                        "Combinação de produto e COSIF inválida."));
        if (!"A".equals(produtoCosif.getStaStatus())) {
            throw new IllegalArgumentException("Produto COSIF inativo.");
        }
    }
}
