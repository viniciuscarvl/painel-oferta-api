# Painel de Gestão de Oferta Ambulatorial — API

Backend do MVP do painel de gestão de oferta da secretaria de saúde. A API cadastra itens de agendamento, Geres e unidades executantes, registra ofertas de vagas com cotas por Geres, produção, remanejamentos e movimentos de fila, e calcula o painel de indicadores (cobertura, pressão da fila, score de risco, classificação e diagnóstico assistencial).

O que foi implementado segue os documentos de requisitos e de arquitetura do repositório [painel-oferta-docs](https://github.com/viniciuscarvl/painel-oferta-docs). O frontend está em [painel-oferta-web](https://github.com/viniciuscarvl/painel-oferta-web).

## Tecnologias

| Item | Versão |
|---|---|
| Java | 25 |
| Spring Boot | 4.2 (Web, Security, OAuth2 Resource Server, Data JPA, Validation, DevTools) |
| Banco | PostgreSQL 17 com Flyway |
| Build | Maven 3.9 |
| Outras | Lombok (apenas nas entidades JPA), JUnit 5, Mockito, AssertJ |

## Arquitetura

O código segue a Clean Architecture, com as dependências apontando sempre para dentro:

```
br.com.painelofertas
├── domain           regras de negócio em Java puro (entidades, regras RN01–RN20, portas de repositório)
├── application      casos de uso UC01–UC11 e portas de saída (transação, token, senha, usuário atual)
└── infrastructure   adaptadores: web (controllers, DTOs, tratamento de erros), persistence (JPA e JDBC),
                     security (JWT, BCrypt) e config (montagem dos casos de uso)
```

O domínio e os casos de uso não conhecem Spring nem JPA. A camada de infraestrutura converte entidades JPA em objetos de domínio por meio de mappers, e os casos de uso são registrados como beans em `UseCaseConfig`.

## Como executar com Docker

Pré-requisito: Docker com Compose.

```bash
docker compose up --build
```

O Compose sobe o PostgreSQL (`db`) e a API (`api`). O Flyway cria o esquema e carrega os dados iniciais na primeira execução. A API fica em http://localhost:8080.

Para apagar o banco e começar do zero:

```bash
docker compose down -v
```

### Variáveis de ambiente

| Variável | Padrão | Uso |
|---|---|---|
| `SPRING_DATASOURCE_URL` | `jdbc:postgresql://localhost:5432/painel_oferta` | URL do banco |
| `SPRING_DATASOURCE_USERNAME` / `SPRING_DATASOURCE_PASSWORD` | `painel` / `painel` | Credenciais do banco |
| `APP_JWT_SEGREDO` | valor de desenvolvimento | Segredo do token JWT, com pelo menos 32 caracteres. Troque em produção. |
| `APP_JWT_VALIDADE_HORAS` | `8` | Validade do token |
| `APP_CORS_ORIGENS` | `http://localhost:4200` | Origens liberadas para o frontend, separadas por vírgula |
| `PORT` | `8080` | Porta HTTP |

## Como executar sem Docker

Com Java 25 e um PostgreSQL local (banco `painel_oferta`, usuário e senha `painel`):

```bash
docker compose up -d db   # opcional: sobe só o banco
./mvnw spring-boot:run    # ou: mvn spring-boot:run
```

## Testes

```bash
mvn test
```

Os testes de unidade cobrem a calculadora de indicadores (incluindo os 10 itens de abril/2026 do painel de referência, com a mesma classificação e o mesmo diagnóstico), as regras de oferta, cotas e remanejamento, e os casos de uso de remanejamento e de fila.

## Usuários iniciais

| E-mail | Senha | Perfil |
|---|---|---|
| admin@painel.local | Admin@123 | Administrador |
| gestor.central@painel.local | Gestor@123 | Gestor central (GRAMB) |
| gestor.regional@painel.local | Regional@123 | Gestor regional (IV Geres) |

Troque essas senhas antes de qualquer uso real.

## Dados de exemplo

A migração `V3__dados_exemplo.sql` carrega itens, unidades executantes fictícias e ofertas, produção e fila de março e abril de 2026. Os totais de abril reproduzem os números do painel de referência, para que o resultado possa ser conferido. Unidades e distribuição por Geres são fictícias.

## Principais endpoints

Todos os endpoints, exceto o login, exigem o cabeçalho `Authorization: Bearer <token>`. Competências usam o formato `AAAA-MM`.

| Método | Caminho | Perfis |
|---|---|---|
| POST | `/api/auth/login` | público |
| GET | `/api/itens-agendamento`, `/api/geres`, `/api/unidades-executantes` | todos |
| POST, PUT, PATCH `…/{id}/ativar` e `…/{id}/inativar` | cadastros acima | administrador |
| GET | `/api/ofertas`, `/api/ofertas/{id}` | todos |
| POST, DELETE | `/api/ofertas` | administrador, gestor central |
| PUT | `/api/ofertas/{id}/producao` | administrador, gestor central |
| POST | `/api/ofertas/{id}/remanejamentos` | administrador, gestor central |
| GET | `/api/remanejamentos` | todos |
| GET, PUT | `/api/movimentos-fila` | todos; o gestor regional só registra a própria Geres |
| GET | `/api/painel`, `/api/painel/competencias`, `/api/painel/itens/{itemId}` | todos |
| GET, PUT | `/api/parametros` | leitura para todos, alteração pelo administrador |

Os erros seguem o formato Problem Details (RFC 9457): 400 para dados inválidos, 401 sem autenticação, 403 sem permissão, 404 para registro inexistente, 409 para conflito no banco e 422 para regra de negócio violada.
