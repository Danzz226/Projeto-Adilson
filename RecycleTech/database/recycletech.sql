-- =====================================================================
--  RecycleTech - Descarte correto de lixo eletrônico
--  Banco de dados MySQL 8.x
--  Execute:  mysql -u root -p < recycletech.sql
-- =====================================================================

DROP DATABASE IF EXISTS recycletech;
CREATE DATABASE recycletech CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE recycletech;

-- ---------------------------------------------------------------------
-- 1. USUARIO  (login do sistema: admin, operador ou cidadão)
-- ---------------------------------------------------------------------
CREATE TABLE usuario (
    id                INT AUTO_INCREMENT PRIMARY KEY,
    login             VARCHAR(120) NOT NULL UNIQUE,          -- e-mail
    senha_hash        VARCHAR(255) NOT NULL,                 -- PBKDF2
    perfil            ENUM('admin','operador','cidadao') NOT NULL DEFAULT 'cidadao',
    nome_exibicao     VARCHAR(120) NOT NULL,
    ativo             BOOLEAN NOT NULL DEFAULT TRUE,
    tentativas_login  INT NOT NULL DEFAULT 0,
    ultimo_acesso     DATETIME NULL,
    data_criacao      DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    data_atualizacao  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- ---------------------------------------------------------------------
-- 2. FUNCIONARIO  (ligado a um usuário)
-- ---------------------------------------------------------------------
CREATE TABLE funcionario (
    id                INT AUTO_INCREMENT PRIMARY KEY,
    usuario_id        INT NULL UNIQUE,
    nome              VARCHAR(120) NOT NULL,
    cpf               CHAR(14) NOT NULL UNIQUE,
    telefone          VARCHAR(20),
    email             VARCHAR(120),
    cargo             ENUM('motorista','coletor','operador','supervisor','administrativo') NOT NULL,
    cnh               VARCHAR(20),
    data_admissao     DATE NOT NULL,
    salario           DECIMAL(10,2),
    ativo             BOOLEAN NOT NULL DEFAULT TRUE,
    data_criacao      DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_funcionario_usuario FOREIGN KEY (usuario_id) REFERENCES usuario(id) ON DELETE SET NULL
) ENGINE=InnoDB;

-- ---------------------------------------------------------------------
-- 3. BAIRRO
-- ---------------------------------------------------------------------
CREATE TABLE bairro (
    id                  INT AUTO_INCREMENT PRIMARY KEY,
    nome                VARCHAR(100) NOT NULL,
    regiao              ENUM('Centro','Norte','Sul','Leste','Oeste') NOT NULL,
    cidade              VARCHAR(100) NOT NULL DEFAULT 'Mogi das Cruzes',
    uf                  CHAR(2) NOT NULL DEFAULT 'SP',
    cep_inicial         CHAR(9),
    cep_final           CHAR(9),
    populacao_estimada  INT,
    observacao          VARCHAR(255),
    ativo               BOOLEAN NOT NULL DEFAULT TRUE,
    data_criacao        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY uk_bairro (nome, cidade)
) ENGINE=InnoDB;

-- ---------------------------------------------------------------------
-- 4. PONTO_COLETA  (ecoponto)
-- ---------------------------------------------------------------------
CREATE TABLE ponto_coleta (
    id                  INT AUTO_INCREMENT PRIMARY KEY,
    bairro_id           INT NOT NULL,
    nome                VARCHAR(120) NOT NULL,
    logradouro          VARCHAR(150) NOT NULL,
    numero              VARCHAR(10),
    cep                 CHAR(9),
    telefone            VARCHAR(20),
    horario_abertura    TIME NOT NULL,
    horario_fechamento  TIME NOT NULL,
    dias_funcionamento  VARCHAR(60) NOT NULL DEFAULT 'Seg a Sex',
    latitude            DECIMAL(10,7),
    longitude           DECIMAL(10,7),
    ativo               BOOLEAN NOT NULL DEFAULT TRUE,
    data_criacao        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_ponto_bairro FOREIGN KEY (bairro_id) REFERENCES bairro(id)
) ENGINE=InnoDB;

-- ---------------------------------------------------------------------
-- 5. MATERIAL
-- ---------------------------------------------------------------------
CREATE TABLE material (
    id                   INT AUTO_INCREMENT PRIMARY KEY,
    codigo               VARCHAR(20) NOT NULL UNIQUE,
    nome                 VARCHAR(100) NOT NULL,
    categoria            ENUM('papel','plastico','metal','vidro','eletronico','entulho','organico','outro') NOT NULL,
    unidade_medida       ENUM('kg','un','l','m3') NOT NULL DEFAULT 'kg',
    descricao            VARCHAR(255),
    perigoso             BOOLEAN NOT NULL DEFAULT FALSE,
    instrucoes_descarte  VARCHAR(500),
    valor_referencia_kg  DECIMAL(10,2),
    ativo                BOOLEAN NOT NULL DEFAULT TRUE,
    data_criacao         DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- ---------------------------------------------------------------------
-- 6. PONTO_MATERIAL  (quais materiais cada ponto aceita)
-- ---------------------------------------------------------------------
CREATE TABLE ponto_material (
    id                  INT AUTO_INCREMENT PRIMARY KEY,
    ponto_coleta_id     INT NOT NULL,
    material_id         INT NOT NULL,
    capacidade_maxima   DECIMAL(10,2),
    quantidade_atual    DECIMAL(10,2) NOT NULL DEFAULT 0,
    aceita_desde        DATE,
    observacao          VARCHAR(255),
    ativo               BOOLEAN NOT NULL DEFAULT TRUE,
    data_criacao        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    data_atualizacao    DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    UNIQUE KEY uk_ponto_material (ponto_coleta_id, material_id),
    CONSTRAINT fk_pm_ponto    FOREIGN KEY (ponto_coleta_id) REFERENCES ponto_coleta(id) ON DELETE CASCADE,
    CONSTRAINT fk_pm_material FOREIGN KEY (material_id)     REFERENCES material(id)
) ENGINE=InnoDB;

-- ---------------------------------------------------------------------
-- 7. VEICULO
-- ---------------------------------------------------------------------
CREATE TABLE veiculo (
    id                       INT AUTO_INCREMENT PRIMARY KEY,
    placa                    CHAR(8) NOT NULL UNIQUE,
    modelo                   VARCHAR(60) NOT NULL,
    marca                    VARCHAR(60) NOT NULL,
    ano                      SMALLINT,
    tipo                     ENUM('caminhao','van','utilitario','carro') NOT NULL DEFAULT 'caminhao',
    capacidade_kg            DECIMAL(10,2) NOT NULL,
    renavam                  VARCHAR(11) UNIQUE,
    km_atual                 INT NOT NULL DEFAULT 0,
    data_ultima_manutencao   DATE,
    ativo                    BOOLEAN NOT NULL DEFAULT TRUE,
    data_criacao             DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- ---------------------------------------------------------------------
-- 8. ROTA
-- ---------------------------------------------------------------------
CREATE TABLE rota (
    id               INT AUTO_INCREMENT PRIMARY KEY,
    nome             VARCHAR(100) NOT NULL,
    dia_semana       ENUM('segunda','terca','quarta','quinta','sexta','sabado','domingo') NOT NULL,
    turno            ENUM('manha','tarde','noite') NOT NULL,
    veiculo_id       INT NOT NULL,
    motorista_id     INT NOT NULL,
    horario_inicio   TIME,
    horario_fim      TIME,
    distancia_km     DECIMAL(8,2),
    observacao       VARCHAR(255),
    ativo            BOOLEAN NOT NULL DEFAULT TRUE,
    data_criacao     DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_rota_veiculo   FOREIGN KEY (veiculo_id)   REFERENCES veiculo(id),
    CONSTRAINT fk_rota_motorista FOREIGN KEY (motorista_id) REFERENCES funcionario(id)
) ENGINE=InnoDB;

-- ---------------------------------------------------------------------
-- 9. ROTA_BAIRRO  (bairros atendidos por rota, em ordem)
-- ---------------------------------------------------------------------
CREATE TABLE rota_bairro (
    id                  INT AUTO_INCREMENT PRIMARY KEY,
    rota_id             INT NOT NULL,
    bairro_id           INT NOT NULL,
    ordem               INT NOT NULL,
    horario_previsto    TIME,
    tempo_estimado_min  INT,
    distancia_km        DECIMAL(8,2),
    observacao          VARCHAR(255),
    ativo               BOOLEAN NOT NULL DEFAULT TRUE,
    data_criacao        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY uk_rota_bairro (rota_id, bairro_id),
    UNIQUE KEY uk_rota_ordem  (rota_id, ordem),
    CONSTRAINT fk_rb_rota   FOREIGN KEY (rota_id)   REFERENCES rota(id) ON DELETE CASCADE,
    CONSTRAINT fk_rb_bairro FOREIGN KEY (bairro_id) REFERENCES bairro(id)
) ENGINE=InnoDB;

-- ---------------------------------------------------------------------
-- 10. SOLICITANTE  (cidadão ou empresa)
-- ---------------------------------------------------------------------
CREATE TABLE solicitante (
    id             INT AUTO_INCREMENT PRIMARY KEY,
    usuario_id     INT NULL UNIQUE,
    tipo           ENUM('PF','PJ') NOT NULL DEFAULT 'PF',
    nome           VARCHAR(150) NOT NULL,
    cpf_cnpj       VARCHAR(18) NOT NULL UNIQUE,
    telefone       VARCHAR(20),
    email          VARCHAR(120),
    cep            CHAR(9),
    logradouro     VARCHAR(150),
    numero         VARCHAR(10),
    complemento    VARCHAR(60),
    cidade         VARCHAR(100),
    bairro_id      INT NULL,
    ativo          BOOLEAN NOT NULL DEFAULT TRUE,
    data_criacao   DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_solic_usuario FOREIGN KEY (usuario_id) REFERENCES usuario(id) ON DELETE SET NULL,
    CONSTRAINT fk_solic_bairro  FOREIGN KEY (bairro_id)  REFERENCES bairro(id)
) ENGINE=InnoDB;

-- ---------------------------------------------------------------------
-- 11. AGENDAMENTO
-- ---------------------------------------------------------------------
CREATE TABLE agendamento (
    id                INT AUTO_INCREMENT PRIMARY KEY,
    codigo_rastreio   CHAR(10) NOT NULL UNIQUE,
    solicitante_id    INT NOT NULL,
    rota_id           INT NULL,
    data_solicitacao  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    data_agendada     DATE NOT NULL,
    turno_preferido   ENUM('manha','tarde','noite') NOT NULL DEFAULT 'manha',
    cep               CHAR(9),
    logradouro        VARCHAR(150) NOT NULL,
    numero            VARCHAR(10),
    bairro_id         INT NULL,
    descricao_itens   VARCHAR(500) NOT NULL,
    peso_estimado_kg  DECIMAL(10,2),
    status            ENUM('pendente','agendado','concluido','cancelado') NOT NULL DEFAULT 'pendente',
    observacao        VARCHAR(255),
    data_atualizacao  DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_ag_solicitante FOREIGN KEY (solicitante_id) REFERENCES solicitante(id),
    CONSTRAINT fk_ag_rota        FOREIGN KEY (rota_id)        REFERENCES rota(id) ON DELETE SET NULL,
    CONSTRAINT fk_ag_bairro      FOREIGN KEY (bairro_id)      REFERENCES bairro(id)
) ENGINE=InnoDB;

-- ---------------------------------------------------------------------
-- 12. COLETA  (coleta realizada; gera o certificado)
-- ---------------------------------------------------------------------
CREATE TABLE coleta (
    id                      INT AUTO_INCREMENT PRIMARY KEY,
    agendamento_id          INT NULL UNIQUE,
    rota_id                 INT NULL,
    funcionario_id          INT NOT NULL,
    data_coleta             DATE NOT NULL,
    hora_inicio             TIME,
    hora_fim                TIME,
    peso_total_kg           DECIMAL(10,2) NOT NULL DEFAULT 0,
    observacao              VARCHAR(255),
    codigo_certificado      CHAR(12) NULL UNIQUE,
    certificado_emitido_em  DATETIME NULL,
    data_criacao            DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_coleta_agendamento FOREIGN KEY (agendamento_id) REFERENCES agendamento(id),
    CONSTRAINT fk_coleta_rota        FOREIGN KEY (rota_id)        REFERENCES rota(id),
    CONSTRAINT fk_coleta_funcionario FOREIGN KEY (funcionario_id) REFERENCES funcionario(id),
    CONSTRAINT ck_coleta_origem CHECK (agendamento_id IS NOT NULL OR rota_id IS NOT NULL)
) ENGINE=InnoDB;

-- ---------------------------------------------------------------------
-- 13. ITEM_COLETA  (o que foi recolhido em cada coleta)
-- ---------------------------------------------------------------------
CREATE TABLE item_coleta (
    id               INT AUTO_INCREMENT PRIMARY KEY,
    coleta_id        INT NOT NULL,
    material_id      INT NOT NULL,
    peso_kg          DECIMAL(10,2) NOT NULL,
    quantidade       INT NOT NULL DEFAULT 1,
    condicao         ENUM('funcionando','defeito','sucata') NOT NULL DEFAULT 'sucata',
    destino          ENUM('reciclagem','reuso','descontaminacao','aterro') NOT NULL DEFAULT 'reciclagem',
    valor_estimado   DECIMAL(10,2),
    observacao       VARCHAR(255),
    data_criacao     DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_item_coleta   FOREIGN KEY (coleta_id)   REFERENCES coleta(id) ON DELETE CASCADE,
    CONSTRAINT fk_item_material FOREIGN KEY (material_id) REFERENCES material(id),
    CONSTRAINT ck_item_peso CHECK (peso_kg > 0)
) ENGINE=InnoDB;

-- =====================================================================
--  DADOS INICIAIS
--  Senhas (hash PBKDF2 gerado pelo SenhaUtil):
--    admin@recycletech.com    / admin123
--    operador@recycletech.com / operador123
--    maria.souza@gmail.com    / maria123
-- =====================================================================
INSERT INTO usuario (login, senha_hash, perfil, nome_exibicao) VALUES
('admin@recycletech.com',    'pbkdf2$120000$ZU2Qafmp7/N4TPJ14esLZA==$jGqh1InjJZRLNftGGNN329qWCag4jD98DJNfk8NG8n0=',    'admin',    'Administrador'),
('operador@recycletech.com', 'pbkdf2$120000$6S714aBL9Z5RrzThY6Z6jw==$mgfMIotizAkofbKobPy1Rhk6NG+MlHef0gttpoxUEAc=', 'operador', 'Carlos Lima'),
('maria.souza@gmail.com',    'pbkdf2$120000$9VFtmLt8XklO+PqScwMCHw==$jt0Rl2KEW/vBnizHnEqrYu24fCSCE7mF8DsN+52QAYk=',    'cidadao',  'Maria Souza');

INSERT INTO funcionario (usuario_id, nome, cpf, telefone, email, cargo, cnh, data_admissao, salario) VALUES
(2,    'Carlos Lima',     '111.222.333-96', '(11) 98888-1111', 'operador@recycletech.com', 'operador',  NULL,          '2023-02-01', 3200.00),
(NULL, 'João Pereira',    '222.333.444-05', '(11) 98888-2222', 'joao@recycletech.com',     'motorista', '01234567890', '2022-08-15', 2900.00),
(NULL, 'Ana Rodrigues',   '333.444.555-08', '(11) 98888-3333', 'ana@recycletech.com',      'coletor',   NULL,          '2024-01-10', 2100.00),
(NULL, 'Pedro Alves',     '444.555.666-19', '(11) 98888-4444', 'pedro@recycletech.com',    'motorista', '09876543210', '2021-05-20', 3000.00);

INSERT INTO bairro (nome, regiao, cep_inicial, cep_final, populacao_estimada) VALUES
('Centro',          'Centro', '08700-000', '08710-999', 25000),
('Mogilar',         'Norte',  '08773-000', '08773-999', 18000),
('Vila Oliveira',   'Leste',  '08780-000', '08790-999', 22000),
('Braz Cubas',      'Sul',    '08730-000', '08740-999', 40000),
('César de Souza',  'Leste',  '08820-000', '08830-999', 35000),
('Jundiapeba',      'Oeste',  '08750-000', '08760-999', 45000);

INSERT INTO ponto_coleta (bairro_id, nome, logradouro, numero, cep, telefone, horario_abertura, horario_fechamento, dias_funcionamento, latitude, longitude) VALUES
(1, 'Ecoponto Centro',        'Rua Coronel Souza Franco', '500',  '08710-020', '(11) 4798-1000', '08:00', '17:00', 'Seg a Sáb', -23.5226, -46.1880),
(4, 'Ecoponto Braz Cubas',    'Av. Francisco Ferreira Lopes', '1200', '08735-000', '(11) 4798-2000', '07:00', '18:00', 'Seg a Sex', -23.5390, -46.2120),
(5, 'Ecoponto César de Souza','Rua Dr. Ricardo Vilela', '80', '08820-300', '(11) 4798-3000', '08:00', '16:00', 'Ter a Sáb', -23.5150, -46.1610);

INSERT INTO material (codigo, nome, categoria, unidade_medida, descricao, perigoso, instrucoes_descarte, valor_referencia_kg) VALUES
('ELE-INF', 'Informática (PC, notebook, periféricos)', 'eletronico', 'kg', 'Computadores, monitores, teclados, mouses', FALSE, 'Remover dados pessoais antes do descarte', 1.50),
('ELE-CEL', 'Celulares e tablets',                      'eletronico', 'un', 'Aparelhos móveis e carregadores',           FALSE, 'Remover chip e cartão de memória',           3.00),
('ELE-PIL', 'Pilhas e baterias',                        'eletronico', 'kg', 'Pilhas comuns, alcalinas e baterias',      TRUE,  'Isolar polos com fita adesiva',              0.50),
('ELE-LAM', 'Lâmpadas fluorescentes',                   'eletronico', 'un', 'Contêm mercúrio',                          TRUE,  'Não quebrar; embalar em papel',              0.00),
('ELE-ELD', 'Eletrodomésticos',                         'eletronico', 'kg', 'Geladeiras, micro-ondas, máquinas',         FALSE, 'Agendar coleta para itens grandes',          0.80),
('PAP-GER', 'Papel e papelão',                          'papel',      'kg', 'Caixas, jornais, revistas',                FALSE, 'Manter seco e dobrado',                      0.40),
('PLA-GER', 'Plástico',                                 'plastico',   'kg', 'Embalagens e garrafas PET',                FALSE, 'Lavar antes de descartar',                   0.90),
('MET-GER', 'Metal',                                    'metal',      'kg', 'Latas, cabos e sucata metálica',           FALSE, 'Separar por tipo quando possível',           2.20),
('ENT-GER', 'Entulho',                                  'entulho',    'm3', 'Restos de construção',                     FALSE, 'Somente em ecopontos, até 1 m³',             0.00);

INSERT INTO ponto_material (ponto_coleta_id, material_id, capacidade_maxima, quantidade_atual, aceita_desde) VALUES
(1, 1, 2000, 350, '2024-01-01'), (1, 2, 500, 120, '2024-01-01'), (1, 3, 300, 45, '2024-01-01'), (1, 4, 200, 30, '2024-01-01'),
(2, 1, 3000, 800, '2024-03-01'), (2, 5, 5000, 1200, '2024-03-01'), (2, 8, 4000, 900, '2024-03-01'), (2, 9, 30, 12, '2024-03-01'),
(3, 2, 400, 60, '2024-06-01'),  (3, 3, 300, 80, '2024-06-01'),  (3, 6, 1500, 400, '2024-06-01'), (3, 7, 1500, 300, '2024-06-01');

INSERT INTO veiculo (placa, modelo, marca, ano, tipo, capacidade_kg, renavam, km_atual, data_ultima_manutencao) VALUES
('ABC1D23', 'Accelo 1016', 'Mercedes-Benz', 2021, 'caminhao', 5000.00, '12345678901', 58000, '2026-09-10'),
('EFG4H56', 'Daily 35S14', 'Iveco',         2022, 'van',      1500.00, '23456789012', 31000, '2026-10-02');

INSERT INTO rota (nome, dia_semana, turno, veiculo_id, motorista_id, horario_inicio, horario_fim, distancia_km) VALUES
('Rota Centro-Norte', 'segunda', 'manha', 1, 2, '07:00', '12:00', 32.5),
('Rota Sul-Oeste',    'quarta',  'tarde', 2, 4, '13:00', '18:00', 41.0),
('Rota Leste',        'sexta',   'manha', 1, 2, '07:00', '11:30', 27.8);

INSERT INTO rota_bairro (rota_id, bairro_id, ordem, horario_previsto, tempo_estimado_min, distancia_km) VALUES
(1, 1, 1, '07:15', 60, 5.0), (1, 2, 2, '08:30', 90, 8.5),
(2, 4, 1, '13:20', 120, 12.0), (2, 6, 2, '15:30', 100, 15.0),
(3, 3, 1, '07:20', 90, 9.0), (3, 5, 2, '09:00', 120, 11.0);

INSERT INTO solicitante (usuario_id, tipo, nome, cpf_cnpj, telefone, email, cep, logradouro, numero, cidade, bairro_id) VALUES
(3,    'PF', 'Maria Souza',              '123.456.789-09',     '(11) 90000-0000', 'maria.souza@gmail.com',   '08700-000', 'Rua Maria Souza',        '123', 'Mogi das Cruzes', 1),
(NULL, 'PJ', 'Escola Estadual Mogilar',  '12.345.678/0001-95', '(11) 4799-0000',  'contato@eemogilar.sp.gov.br', '08773-100', 'Av. Vol. Fernando Pinheiro Franco', '900', 'Mogi das Cruzes', 2);

INSERT INTO agendamento (codigo_rastreio, solicitante_id, rota_id, data_solicitacao, data_agendada, turno_preferido, cep, logradouro, numero, bairro_id, descricao_itens, peso_estimado_kg, status) VALUES
('RT7K2M9Q4A', 1, 1,    '2026-11-20 10:15:00', '2026-11-23', 'manha', '08700-000', 'Rua Maria Souza', '123', 1, 'Notebook antigo, 2 celulares e pilhas', 6.00, 'concluido'),
('RT3B8N1X6C', 1, 1,    '2026-12-01 09:00:00', '2026-12-07', 'manha', '08700-000', 'Rua Maria Souza', '123', 1, 'Micro-ondas com defeito',               12.00, 'agendado'),
('RT9P5L2W8E', 2, NULL, '2026-12-02 14:30:00', '2026-12-09', 'tarde', '08773-100', 'Av. Vol. Fernando Pinheiro Franco', '900', 2, '15 monitores e 10 CPUs do laboratório', 180.00, 'pendente');

INSERT INTO coleta (agendamento_id, rota_id, funcionario_id, data_coleta, hora_inicio, hora_fim, peso_total_kg, observacao, codigo_certificado, certificado_emitido_em) VALUES
(1, 1, 3, '2026-11-23', '08:10', '08:25', 5.60, 'Itens entregues embalados', 'CERT2026A001', '2026-11-23 17:00:00');

INSERT INTO item_coleta (coleta_id, material_id, peso_kg, quantidade, condicao, destino, valor_estimado) VALUES
(1, 1, 2.80, 1, 'defeito',     'reciclagem',      4.20),
(1, 2, 0.40, 2, 'funcionando', 'reuso',           6.00),
(1, 3, 2.40, 30, 'sucata',     'descontaminacao', 1.20);
