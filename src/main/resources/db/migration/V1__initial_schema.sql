-- V1__initial_schema.sql

-- Tabela de Usuários
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    full_name VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
    updated_at TIMESTAMP
);

-- Tabela de Categorias
    CREATE TABLE categories (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    user_id BIGINT NOT NULL,
    CONSTRAINT fk_category_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE,
    CONSTRAINT uq_user_category UNIQUE (user_id, name) -- Uma categoria deve ser única para um usuário
);

-- Tabela de Tags
CREATE TABLE tags (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    user_id BIGINT NOT NULL,
    CONSTRAINT fk_tag_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE,
    CONSTRAINT uq_user_tag UNIQUE (user_id, name) -- Uma tag deve ser única para um usuário
);

-- Tabela de Tarefas
CREATE TABLE tasks (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
    due_date TIMESTAMP,
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING', -- ex: 'PENDING', 'COMPLETED'
    priority VARCHAR(20) NOT NULL DEFAULT 'MEDIUM', -- ex: 'LOW', 'MEDIUM', 'HIGH'
    user_id BIGINT NOT NULL,
    category_id BIGINT, -- Categoria é opcional
    CONSTRAINT fk_task_user FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE,
    CONSTRAINT fk_task_category FOREIGN KEY (category_id) REFERENCES categories (id) ON DELETE SET NULL
);

-- Tabela de Junção Tarefa-Tag (Many-to-Many)
CREATE TABLE task_tag (
    task_id BIGINT NOT NULL,
    tag_id BIGINT NOT NULL,
    PRIMARY KEY (task_id, tag_id),
    CONSTRAINT fk_tasktag_task FOREIGN KEY (task_id) REFERENCES tasks (id) ON DELETE CASCADE,
    CONSTRAINT fk_tasktag_tag FOREIGN KEY (tag_id) REFERENCES tags (id) ON DELETE CASCADE
);

-- Tabela de Compartilhamento de Tarefas
CREATE TABLE task_share (
    id BIGSERIAL PRIMARY KEY,
    task_id BIGINT NOT NULL,
    shared_by_user_id BIGINT NOT NULL,
    shared_with_user_id BIGINT NOT NULL,
    permission_level VARCHAR(20) NOT NULL DEFAULT 'READ_ONLY', -- ex: 'READ_ONLY', 'EDIT'
    shared_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
    CONSTRAINT fk_taskshare_task FOREIGN KEY (task_id) REFERENCES tasks (id) ON DELETE CASCADE,
    CONSTRAINT fk_taskshare_shared_by FOREIGN KEY (shared_by_user_id) REFERENCES users (id) ON DELETE CASCADE,
    CONSTRAINT fk_taskshare_shared_with FOREIGN KEY (shared_with_user_id) REFERENCES users (id) ON DELETE CASCADE,
    CONSTRAINT uq_task_sharedwith_user UNIQUE (task_id, shared_with_user_id)
);