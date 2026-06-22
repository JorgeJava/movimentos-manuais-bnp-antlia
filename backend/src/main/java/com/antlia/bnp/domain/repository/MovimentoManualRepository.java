package com.antlia.bnp.domain.repository;

import com.antlia.bnp.domain.model.MovimentoManual;
import com.antlia.bnp.domain.model.MovimentoManualId;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface MovimentoManualRepository extends JpaRepository<MovimentoManual, MovimentoManualId> {

    List<MovimentoManual> findByDatMesAndDatAnoOrderByNumLancamentoAsc(Integer datMes, Integer datAno);

    @Query("""
            SELECT COALESCE(MAX(m.numLancamento), 0)
            FROM MovimentoManual m
            WHERE m.datMes = :mes AND m.datAno = :ano
            """)
    Long findMaxNumLancamentoByMesAndAno(@Param("mes") Integer mes, @Param("ano") Integer ano);
}
