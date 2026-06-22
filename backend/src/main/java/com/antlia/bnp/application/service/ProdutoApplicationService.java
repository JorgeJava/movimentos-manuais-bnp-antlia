package com.antlia.bnp.application.service;

import com.antlia.bnp.application.dto.ProdutoCosifResponse;
import com.antlia.bnp.application.dto.ProdutoResponse;
import com.antlia.bnp.domain.model.Produto;
import com.antlia.bnp.domain.model.ProdutoCosif;
import com.antlia.bnp.domain.repository.ProdutoCosifRepository;
import com.antlia.bnp.domain.repository.ProdutoRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class ProdutoApplicationService {

    private final ProdutoRepository produtoRepository;
    private final ProdutoCosifRepository produtoCosifRepository;

    public ProdutoApplicationService(ProdutoRepository produtoRepository,
                                     ProdutoCosifRepository produtoCosifRepository) {
        this.produtoRepository = produtoRepository;
        this.produtoCosifRepository = produtoCosifRepository;
    }

    public List<ProdutoResponse> listarProdutosAtivos() {
        return produtoRepository.findByStaStatusOrderByDesProdutoAsc("A").stream()
                .map(this::toProdutoResponse)
                .toList();
    }

    public List<ProdutoCosifResponse> listarCosifsPorProduto(String codProduto) {
        return produtoCosifRepository
                .findByCodProdutoAndStaStatusOrderByCodCosifAsc(codProduto, "A").stream()
                .map(this::toProdutoCosifResponse)
                .toList();
    }

    private ProdutoResponse toProdutoResponse(Produto produto) {
        return new ProdutoResponse(produto.getCodProduto(), produto.getDesProduto());
    }

    private ProdutoCosifResponse toProdutoCosifResponse(ProdutoCosif produtoCosif) {
        return new ProdutoCosifResponse(
                produtoCosif.getCodProduto(),
                produtoCosif.getCodCosif(),
                produtoCosif.getCodClassificacao(),
                produtoCosif.getDescricaoExibicao()
        );
    }
}
