-- Esquema inicial do Painel de Gestão de Oferta Ambulatorial.
-- Competências são gravadas como o primeiro dia do mês.

create table geres (
    id             bigserial primary key,
    numero         integer      not null unique check (numero between 1 and 99),
    nome           varchar(100) not null,
    municipio_sede varchar(100) not null,
    ativo          boolean      not null default true
);

create table item_agendamento (
    id     bigserial primary key,
    codigo varchar(20)  not null unique,
    nome   varchar(150) not null,
    tipo   varchar(20)  not null check (tipo in ('CONSULTA', 'EXAME')),
    ativo  boolean      not null default true
);

create table unidade_executante (
    id        bigserial primary key,
    cnes      char(7)      not null unique check (cnes ~ '^[0-9]{7}$'),
    nome      varchar(150) not null,
    municipio varchar(100) not null,
    nivel     varchar(20)  not null check (nivel in ('CENTRAL', 'REGIONAL')),
    geres_id  bigint       not null references geres (id),
    ativo     boolean      not null default true
);

create table oferta_vagas (
    id          bigserial primary key,
    competencia date   not null check (extract(day from competencia) = 1),
    item_id     bigint not null references item_agendamento (id),
    unidade_id  bigint not null references unidade_executante (id),
    constraint uk_oferta_competencia_item_unidade unique (competencia, item_id, unidade_id)
);

create table cota_geres (
    id                      bigserial primary key,
    oferta_id               bigint  not null references oferta_vagas (id) on delete cascade,
    geres_id                bigint  not null references geres (id),
    vagas_ofertadas         integer not null check (vagas_ofertadas >= 0),
    vagas_ocupadas          integer not null default 0 check (vagas_ocupadas >= 0),
    atendimentos_realizados integer not null default 0 check (atendimentos_realizados >= 0),
    faltas                  integer not null default 0 check (faltas >= 0),
    constraint uk_cota_oferta_geres unique (oferta_id, geres_id),
    constraint ck_cota_ocupadas check (vagas_ocupadas <= vagas_ofertadas),
    constraint ck_cota_producao check (atendimentos_realizados + faltas <= vagas_ocupadas)
);

create table usuario (
    id         bigserial primary key,
    nome       varchar(150) not null,
    email      varchar(150) not null unique,
    senha_hash varchar(100) not null,
    perfil     varchar(30)  not null check (perfil in ('ADMINISTRADOR', 'GESTOR_CENTRAL', 'GESTOR_REGIONAL')),
    geres_id   bigint references geres (id),
    ativo      boolean      not null default true,
    constraint ck_usuario_regional_com_geres check (perfil <> 'GESTOR_REGIONAL' or geres_id is not null)
);

create table remanejamento (
    id               bigserial primary key,
    oferta_id        bigint       not null references oferta_vagas (id) on delete cascade,
    geres_origem_id  bigint       not null references geres (id),
    geres_destino_id bigint       not null references geres (id),
    quantidade       integer      not null check (quantidade > 0),
    justificativa    varchar(500) not null,
    usuario_id       bigint       not null references usuario (id),
    usuario_nome     varchar(150) not null,
    data_hora        timestamp    not null,
    constraint ck_remanejamento_geres check (geres_origem_id <> geres_destino_id)
);

create table movimento_fila (
    id          bigserial primary key,
    competencia date    not null check (extract(day from competencia) = 1),
    item_id     bigint  not null references item_agendamento (id),
    geres_id    bigint  not null references geres (id),
    fila_atual  integer not null check (fila_atual >= 0),
    entradas    integer not null check (entradas >= 0),
    saidas      integer not null check (saidas >= 0),
    constraint uk_movimento_competencia_item_geres unique (competencia, item_id, geres_id)
);

create table parametros_painel (
    id                           smallint primary key check (id = 1),
    ocupacao_minima              numeric(5, 4) not null,
    cobertura_maxima_equilibrio  numeric(6, 4) not null,
    cobertura_minima_risco_vazio numeric(6, 4) not null,
    peso_insuficiencia_oferta    numeric(6, 4) not null,
    limite_verde                 numeric(8, 4) not null,
    limite_amarelo               numeric(8, 4) not null,
    limite_laranja               numeric(8, 4) not null
);

create index ix_oferta_competencia on oferta_vagas (competencia);
create index ix_cota_geres on cota_geres (geres_id);
create index ix_movimento_competencia on movimento_fila (competencia);
create index ix_remanejamento_oferta on remanejamento (oferta_id);
