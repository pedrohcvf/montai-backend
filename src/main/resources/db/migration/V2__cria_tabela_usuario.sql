CREATE TABLE usuario(
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    nome VARCHAR(150) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    senha_hash VARCHAR(100) NOT NULL,
    cpf_cifrado VARCHAR (255) NOT NULL,
    cpf_hash VARCHAR(255) NOT NULL UNIQUE,
    termos_aceitos_em TIMESTAMP NOT NULL,
    termos_versao VARCHAR(20) NOT NULL,
    email_confirmado BOOLEAN NOT NULL DEFAULT FALSE,
    criado_em TIMESTAMP NOT NULL  DEFAULT CURRENT_TIMESTAMP
);