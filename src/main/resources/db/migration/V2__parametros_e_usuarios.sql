-- Parâmetros padrão do painel (premissa P1) e usuários iniciais, um por perfil.

insert into parametros_painel (id, ocupacao_minima, cobertura_maxima_equilibrio, cobertura_minima_risco_vazio,
                               peso_insuficiencia_oferta, limite_verde, limite_amarelo, limite_laranja)
values (1, 0.70, 1.30, 0.90, 0.70, 1.5, 3.0, 5.0);

insert into geres (id, numero, nome, municipio_sede) values
    (1, 1, 'I Geres', 'Recife'),
    (2, 2, 'II Geres', 'Limoeiro'),
    (3, 3, 'III Geres', 'Palmares'),
    (4, 4, 'IV Geres', 'Caruaru'),
    (5, 5, 'V Geres', 'Garanhuns'),
    (6, 6, 'VI Geres', 'Arcoverde'),
    (7, 7, 'VII Geres', 'Salgueiro'),
    (8, 8, 'VIII Geres', 'Petrolina'),
    (9, 9, 'IX Geres', 'Ouricuri'),
    (10, 10, 'X Geres', 'Afogados da Ingazeira'),
    (11, 11, 'XI Geres', 'Serra Talhada'),
    (12, 12, 'XII Geres', 'Goiana');
select setval('geres_id_seq', 12);

-- Senhas iniciais: Admin@123, Gestor@123 e Regional@123 (troque após a instalação).
insert into usuario (id, nome, email, senha_hash, perfil, geres_id) values
    (1, 'Administrador do Sistema', 'admin@painel.local',
     '$2a$10$8Ap/zOjQC921cP60FvYH1eKhVq7k9pMDlwdCEs0kanhGZIUehCcD6', 'ADMINISTRADOR', null),
    (2, 'Gestor Central GRAMB', 'gestor.central@painel.local',
     '$2a$10$BNJerMyonzpVop8r3FThL.w72t.RvgGmUaRZGGVgDE9f969OGBjGG', 'GESTOR_CENTRAL', null),
    (3, 'Gestor Regional IV Geres', 'gestor.regional@painel.local',
     '$2a$10$Lnlbm7HFZRs8jr7EMUFns.rf9IzTZhx1FNuULJc8HvIq0Ir2/hHF2', 'GESTOR_REGIONAL', 4);
select setval('usuario_id_seq', 3);
