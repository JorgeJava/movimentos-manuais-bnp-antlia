package com.antlia.bnp.domain.repository;

import com.antlia.bnp.domain.model.ProdutoCosif;
import com.antlia.bnp.domain.model.ProdutoCosifId;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoCosifRepository extends JpaRepository<ProdutoCosif, ProdutoCosifId> {

    List<ProdutoCosif> findByCodProdutoAndStaStatusOrderByCodCosifAsc(String codProduto, String staStatus);
}
