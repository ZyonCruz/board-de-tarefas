# Board de Tarefas

Um sistema de gerenciamento de boards de tarefas em linha de comando, desenvolvido em Java e usando MySQL para persistência de dados.

## Funcionalidades

- **Gerenciar Boards:** Criar, listar, acessar e excluir boards.
- **Gerenciar Colunas:** Criar, listar e excluir colunas para organizar as tarefas.
- **Gerenciar Cards:** Criar, listar e excluir cards (tarefas) dentro das colunas.

## Tecnologias Utilizadas

- **Java 17+**
- **MySQL 8.0+**
- **MySQL Connector/J 9.4.0**

## Como Executar

### 1. Pré-requisitos

Certifique-se de ter o Java Development Kit (JDK) e o MySQL instalados e configurados.

### 2. Configuração do Banco de Dados

Crie o banco de dados e as tabelas usando os comandos SQL abaixo no seu cliente MySQL:

```sql
CREATE DATABASE IF NOT EXISTS board_de_tarefas;
USE board_de_tarefas;

CREATE TABLE IF NOT EXISTS boards (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS columns (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    type VARCHAR(50),
    board_id INT,
    column_order INT,
    FOREIGN KEY (board_id) REFERENCES boards(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS cards (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    creation_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    is_blocked BOOLEAN DEFAULT FALSE,
    reason_for_blocking VARCHAR(255),
    column_id INT,
    FOREIGN KEY (column_id) REFERENCES columns(id) ON DELETE CASCADE
);