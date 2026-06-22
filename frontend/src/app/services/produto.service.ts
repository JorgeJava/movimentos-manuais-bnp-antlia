import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Produto, ProdutoCosif } from '../models/movimento.model';

@Injectable({ providedIn: 'root' })
export class ProdutoService {
  private readonly apiUrl = 'http://localhost:8080/api/produtos';

  constructor(private readonly http: HttpClient) {}

  listarProdutos(): Observable<Produto[]> {
    return this.http.get<Produto[]>(this.apiUrl);
  }

  listarCosifs(codProduto: string): Observable<ProdutoCosif[]> {
    return this.http.get<ProdutoCosif[]>(`${this.apiUrl}/${codProduto}/cosifs`);
  }
}
