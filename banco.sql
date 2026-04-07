CREATE DATABASE cafe_gestor;
USE cafe_gestor;

-- FUNCIONARIO
CREATE TABLE funcionario (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100),
    funcao VARCHAR(50),
    contato VARCHAR(50)
);

-- BALAIO
CREATE TABLE balaio (
    id INT AUTO_INCREMENT PRIMARY KEY,
    funcionario VARCHAR(100),
    quantidade INT,
    data DATE
);

-- ESTOQUE
CREATE TABLE estoque (
    id INT AUTO_INCREMENT PRIMARY KEY,
    tipo_cafe VARCHAR(50),
    quantidade INT,
    nota VARCHAR(255)
);