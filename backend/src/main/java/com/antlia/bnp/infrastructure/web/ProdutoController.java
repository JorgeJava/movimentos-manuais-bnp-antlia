package com.antlia.bnp.infrastructure.web;

import com.antlia.bnp.application.dto.ProdutoCosifResponse;
import com.antlia.bnp.application.dto.ProdutoResponse;
import com.antlia.bnp.application.service.ProdutoApplicationService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

    private final ProdutoApplicationService produtoApplicationService;

    public ProdutoController(ProdutoApplicationService produtoApplicationService) {
        this.produtoApplicationService = produtoApplicationService;
    }

    @GetMapping
    public List<ProdutoResponse> listarProdutos() {
        return produtoApplicationService.listarProdutosAtivos();
    }

    @GetMapping("/{codProduto}/cosifs")
    public List<ProdutoCosifResponse> listarCosifs(@PathVariable String codProduto) {
        return produtoApplicationService.listarCosifsPorProduto(codProduto);
    }
}
