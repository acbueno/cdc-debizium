CREATE TABLE IF NOT EXISTS customers (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255)
);

-- Habilita a replicação lógica para todas as tabelas
ALTER SYSTEM SET wal_level = logical;
