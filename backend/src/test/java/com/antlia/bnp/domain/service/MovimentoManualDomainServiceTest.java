package com.antlia.bnp.domain.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.antlia.bnp.domain.model.MovimentoManual;
import com.antlia.bnp.domain.repository.MovimentoManualRepository;
import java.math.BigDecimal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Transactional
class MovimentoManualDomainServiceTest {

    @Autowired
    private MovimentoManualDomainService domainService;

    @Autowired
    private MovimentoManualRepository movimentoManualRepository;

    @BeforeEach
    void limparMovimentos() {
        movimentoManualRepository.deleteAll();
    }

    @Test
    void deveCalcularProximoNumeroLancamentoComoUmQuandoNaoExistemRegistros() {
        Long proximo = domainService.calcularProximoNumeroLancamento(2, 2019);
        assertThat(proximo).isEqualTo(1L);
    }

    @Test
    void deveIncrementarNumeroLancamentoParaMesmoMesAno() {
        domainService.incluirMovimento(2, 2019, "P001", "12345678901",
                "Primeiro", new BigDecimal("150.00"));
        domainService.incluirMovimento(2, 2019, "P002", "98765432101",
                "Segundo", new BigDecimal("250.89"));

        Long proximo = domainService.calcularProximoNumeroLancamento(2, 2019);
        assertThat(proximo).isEqualTo(3L);
    }

    @Test
    void deveManterSequenciaIndependentePorMesAno() {
        domainService.incluirMovimento(2, 2019, "P001", "12345678901",
                "Fev 2019", new BigDecimal("100.00"));
        domainService.incluirMovimento(3, 2019, "P001", "12345678901",
                "Mar 2019", new BigDecimal("200.00"));

        assertThat(domainService.calcularProximoNumeroLancamento(2, 2019)).isEqualTo(2L);
        assertThat(domainService.calcularProximoNumeroLancamento(3, 2019)).isEqualTo(2L);
    }

    @Test
    void deveDefinirUsuarioPadraoEDataMovimentoAoIncluir() {
        MovimentoManual movimento = domainService.incluirMovimento(
                2, 2019, "P001", "12345678901", "TESTE DESC", new BigDecimal("150.00"));

        assertThat(movimento.getCodUsuario()).isEqualTo("TESTE");
        assertThat(movimento.getDatMovimento()).isNotNull();
        assertThat(movimento.getNumLancamento()).isEqualTo(1L);
    }

    @Test
    void deveRejeitarProdutoCosifInvalido() {
        assertThatThrownBy(() -> domainService.incluirMovimento(
                2, 2019, "P001", "99999999999", "Inválido", new BigDecimal("10.00")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("inválida");
    }
}
