-- =====================================================================
--  RecycleTech - Banco de dados SIMPLES (versão mínima, 4 tabelas)
--  MySQL 8.x
--  Execute:  mysql -u root -p < recycletech_simples.sql
-- =====================================================================

DROP DATABASE IF EXISTS recycletech_simples;
CREATE DATABASE recycletech_simples CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE recycletech_simples;

-- Quem usa o sistema
CREATE TABLE usuario (
    id      INT AUTO_INCREMENT PRIMARY KEY,
    nome    VARCHAR(100) NOT NULL,
    email   VARCHAR(100) NOT NULL UNIQUE,
    senha   VARCHAR(255) NOT NULL,
    perfil  ENUM('admin','cidadao') NOT NULL DEFAULT 'cidadao'
);

-- Onde o lixo eletrônico pode ser entregue
CREATE TABLE ponto_coleta (
    id        INT AUTO_INCREMENT PRIMARY KEY,
    nome      VARCHAR(100) NOT NULL,
    endereco  VARCHAR(200) NOT NULL,
    bairro    VARCHAR(100) NOT NULL,
    horario   VARCHAR(50)
);

-- O que pode ser descartado
CREATE TABLE material (
    id         INT AUTO_INCREMENT PRIMARY KEY,
    nome       VARCHAR(100) NOT NULL,
    categoria  VARCHAR(50)  NOT NULL
);

-- Cada descarte feito por um usuário
CREATE TABLE descarte (
    id               INT AUTO_INCREMENT PRIMARY KEY,
    usuario_id       INT NOT NULL,
    ponto_coleta_id  INT NOT NULL,
    material_id      INT NOT NULL,
    data_descarte    DATE NOT NULL,
    peso_kg          DECIMAL(8,2),
    status           ENUM('pendente','concluido','cancelado') NOT NULL DEFAULT 'pendente',
    FOREIGN KEY (usuario_id)      REFERENCES usuario(id),
    FOREIGN KEY (ponto_coleta_id) REFERENCES ponto_coleta(id),
    FOREIGN KEY (material_id)     REFERENCES material(id)
);

-- ---------------------------------------------------------------------
-- Dados de exemplo
-- ---------------------------------------------------------------------
INSERT INTO usuario (nome, email, senha, perfil) VALUES
('Administrador', 'admin@recycletech.com', 'admin123', 'admin'),
('Maria Souza',   'maria@email.com',       'maria123', 'cidadao'),
('João Lima',     'joao@email.com',        'joao123',  'cidadao');

INSERT INTO ponto_coleta (nome, endereco, bairro, horario) VALUES
('Ecoponto Centro',   'Rua Principal, 100',  'Centro',     '08:00 - 17:00'),
('Ecoponto Jardim',   'Av. das Flores, 250', 'Jardim',     '09:00 - 18:00'),
('Ecoponto Vila Nova','Rua do Parque, 45',   'Vila Nova',  '08:00 - 16:00');

INSERT INTO material (nome, categoria) VALUES
('Celular',     'Eletrônico'),
('Computador',  'Eletrônico'),
('Pilha',       'Bateria'),
('Monitor',     'Eletrônico'),
('Cabo',        'Acessório');

INSERT INTO descarte (usuario_id, ponto_coleta_id, material_id, data_descarte, peso_kg, status) VALUES
(2, 1, 1, '2026-11-20', 0.30, 'concluido'),
(2, 2, 3, '2026-11-25', 0.10, 'concluido'),
(3, 3, 2, '2026-12-01', 8.50, 'pendente');

-- Consulta de exemplo: descartes com nome do usuário, ponto e material
-- SELECT d.id, u.nome AS usuario, p.nome AS ponto, m.nome AS material,
--        d.data_descarte, d.peso_kg, d.status
-- FROM descarte d
-- JOIN usuario u      ON u.id = d.usuario_id
-- JOIN ponto_coleta p ON p.id = d.ponto_coleta_id
-- JOIN material m     ON m.id = d.material_id;
