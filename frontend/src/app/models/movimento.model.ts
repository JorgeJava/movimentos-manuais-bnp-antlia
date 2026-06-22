export interface Produto {
  codProduto: string;
  desProduto: string;
}

export interface ProdutoCosif {
  codProduto: string;
  codCosif: string;
  codClassificacao: string;
  descricaoExibicao: string;
}

export interface MovimentoManual {
  mes: number;
  ano: number;
  codProduto: string;
  desProduto: string;
  numLancamento: number;
  numLancamentoFormatado: string;
  desDescricao: string;
  valValor: number;
  datMovimento: string;
  codUsuario: string;
}

export interface MovimentoManualRequest {
  mes: number;
  ano: number;
  codProduto: string;
  codCosif: string;
  desDescricao: string;
  valValor: number;
}
