import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { MovimentoManual, MovimentoManualRequest } from '../models/movimento.model';

@Injectable({ providedIn: 'root' })
export class MovimentoService {
  private readonly apiUrl = 'http://localhost:8080/api/movimentos';

  constructor(private readonly http: HttpClient) {}

  listar(mes: number, ano: number): Observable<MovimentoManual[]> {
    const params = new HttpParams()
      .set('mes', mes.toString())
      .set('ano', ano.toString());
    return this.http.get<MovimentoManual[]>(this.apiUrl, { params });
  }

  incluir(request: MovimentoManualRequest): Observable<MovimentoManual> {
    return this.http.post<MovimentoManual>(this.apiUrl, request);
  }

  obterProximoLancamento(mes: number, ano: number): Observable<number> {
    const params = new HttpParams()
      .set('mes', mes.toString())
      .set('ano', ano.toString());
    return this.http.get<number>(`${this.apiUrl}/proximo-lancamento`, { params });
  }
}
