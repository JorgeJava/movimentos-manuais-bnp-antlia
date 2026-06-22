import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Produto, ProdutoCosif, MovimentoManual } from '../../models/movimento.model';
import { ProdutoService } from '../../services/produto.service';
import { MovimentoService } from '../../services/movimento.service';

@Component({
  selector: 'app-movimentos-manuais',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './movimentos-manuais.component.html',
  styleUrl: './movimentos-manuais.component.css'
})
export class MovimentosManuaisComponent implements OnInit {
  mes = '';
  ano = '';
  codProduto = '';
  codCosif = '';
  valValor: number | null = null;
  desDescricao = '';

  camposHabilitados = false;
  carregando = false;
  mensagemErro = '';

  produtos: Produto[] = [];
  cosifs: ProdutoCosif[] = [];
  movimentos: MovimentoManual[] = [];

  constructor(
    private readonly produtoService: ProdutoService,
    private readonly movimentoService: MovimentoService
  ) {}

  ngOnInit(): void {
    const hoje = new Date();
    this.mes = String(hoje.getMonth() + 1).padStart(2, '0');
    this.ano = String(hoje.getFullYear());

    this.produtoService.listarProdutos().subscribe({
      next: (produtos) => (this.produtos = produtos),
      error: () => (this.mensagemErro = 'Erro ao carregar produtos.')
    });

    this.carregarMovimentos();
  }

  onMesAnoChange(): void {
    if (this.mesValido() && this.anoValido()) {
      this.carregarMovimentos();
    }
  }

  onProdutoChange(): void {
    this.codCosif = '';
    this.cosifs = [];

    if (!this.codProduto) {
      return;
    }

    this.produtoService.listarCosifs(this.codProduto).subscribe({
      next: (cosifs) => (this.cosifs = cosifs),
      error: () => (this.mensagemErro = 'Erro ao carregar códigos COSIF.')
    });
  }

  novo(): void {
    this.camposHabilitados = true;
    this.mensagemErro = '';
  }

  limpar(): void {
    this.codProduto = '';
    this.codCosif = '';
    this.valValor = null;
    this.desDescricao = '';
    this.cosifs = [];
    this.mensagemErro = '';
  }

  incluir(): void {
    if (!this.camposHabilitados) {
      return;
    }

    if (!this.formularioValido()) {
      this.mensagemErro = 'Preencha todos os campos obrigatórios corretamente.';
      return;
    }

    this.carregando = true;
    this.mensagemErro = '';

    this.movimentoService.incluir({
      mes: Number(this.mes),
      ano: Number(this.ano),
      codProduto: this.codProduto,
      codCosif: this.codCosif,
      desDescricao: this.desDescricao.trim(),
      valValor: Number(this.valValor)
    }).subscribe({
      next: () => {
        this.limpar();
        this.camposHabilitados = false;
        this.carregarMovimentos();
        this.carregando = false;
      },
      error: (err) => {
        this.mensagemErro = err.error?.message ?? 'Erro ao incluir movimento.';
        this.carregando = false;
      }
    });
  }

  private carregarMovimentos(): void {
    if (!this.mesValido() || !this.anoValido()) {
      this.movimentos = [];
      return;
    }

    this.movimentoService.listar(Number(this.mes), Number(this.ano)).subscribe({
      next: (movimentos) => (this.movimentos = movimentos),
      error: () => (this.mensagemErro = 'Erro ao carregar movimentos.')
    });
  }

  private mesValido(): boolean {
    const mes = Number(this.mes);
    return Number.isInteger(mes) && mes >= 1 && mes <= 12;
  }

  private anoValido(): boolean {
    const ano = Number(this.ano);
    return Number.isInteger(ano) && ano >= 1900 && ano <= 2100;
  }

  private formularioValido(): boolean {
    return this.mesValido()
      && this.anoValido()
      && !!this.codProduto
      && !!this.codCosif
      && !!this.desDescricao.trim()
      && this.valValor !== null
      && this.valValor > 0;
  }

  formatarValor(valor: number): string {
    return valor.toLocaleString('pt-BR', { minimumFractionDigits: 2, maximumFractionDigits: 2 });
  }
}
