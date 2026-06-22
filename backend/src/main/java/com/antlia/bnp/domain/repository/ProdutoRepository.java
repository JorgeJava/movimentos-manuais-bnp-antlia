package com.antlia.bnp.domain.repository;

import com.antlia.bnp.domain.model.Produto;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, String> {

    List<Produto> findByStaStatusOrderByDesProdutoAsc(String staStatus);
}
