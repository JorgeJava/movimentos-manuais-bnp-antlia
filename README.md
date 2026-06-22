# Desafio BNP Paribas & Antlia - Movimentos Manuais

Aplicação full-stack para cadastro e consulta de **Movimentos Manuais**, desenvolvida conforme o desafio técnico Java + Angular.

## Stack tecnológica

| Camada | Tecnologia |
|--------|------------|
| Frontend | Angular 17 |
| Backend | Java 17 + Spring Boot 3.2 |
| Banco de dados | H2 (in-memory) |
| ORM | Hibernate / Spring Data JPA |
| Arquitetura | Camadas + DDD |

## Estrutura do projeto

```
.
├── backend/          # API REST Spring Boot
└── frontend/         # Interface Angular
```

### Backend (camadas DDD)

- **domain** — Entidades, repositórios e regras de negócio
- **application** — DTOs e serviços de orquestração
- **infrastructure** — Controllers REST, CORS e tratamento de erros

### Frontend

- Tela **Movimentos Manuais** com formulário e grid
- Comunicação com a API via HTTP

## Regras de negócio implementadas

1. Grid populado automaticamente ao informar mês e ano
2. Botão **Novo** habilita os campos de cadastro (Produto, Cosif, Valor, Descrição)
3. Combo **Produto** carregado da tabela `PRODUTO` (campo `DES_PRODUTO`)
4. Combo **Cosif** carregado de `PRODUTO_COSIF` no formato `COD_COSIF - (COD_CLASSIFICACAO)`
5. **NR Lançamento** gerado automaticamente (último número do mês/ano + 1)
6. **DAT_MOVIMENTO** preenchido com data/hora atual no momento da gravação
7. **COD_USUARIO** fixo como `"TESTE"`
8. Após incluir: grid atualizado e campos de cadastro desabilitados

## Modelo de dados

- `PRODUTO` — dados de domínio (pré-carregados)
- `PRODUTO_COSIF` — classificação COSIF por produto (pré-carregados)
- `MOVIMENTO_MANUAL` — lançamentos manuais (chave composta conforme ER do desafio)

## Como executar

### Pré-requisitos

- Java 17+
- Maven 3.8+
- Node.js 18+ e npm

### 1. Backend

```bash
cd backend
mvn spring-boot:run
```

API disponível em: `http://localhost:8080`  
Console H2: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:movimentos`)

### 2. Frontend

```bash
cd frontend
npm install
npm start
```

Aplicação em: `http://localhost:4200`

### 3. Testes unitários (backend)

```bash
cd backend
mvn test
```

## Endpoints da API

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/api/produtos` | Lista produtos ativos |
| GET | `/api/produtos/{codProduto}/cosifs` | Lista COSIFs do produto |
| GET | `/api/movimentos?mes=&ano=` | Consulta movimentos por período |
| GET | `/api/movimentos/proximo-lancamento?mes=&ano=` | Próximo número de lançamento |
| POST | `/api/movimentos` | Inclui novo movimento |

## Exemplo de uso

1. Informe **Mês** e **Ano** — o grid é atualizado automaticamente
2. Clique em **Novo** para habilitar o cadastro
3. Selecione **Produto** e **Cosif**, informe **Valor** e **Descrição**
4. Clique em **Incluir** — o registro aparece no grid com NR Lançamento sequencial
