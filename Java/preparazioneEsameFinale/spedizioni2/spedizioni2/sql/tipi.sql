-- Active: 1797326637229@@127.0.0.1@5432@spedizioni@public
CREATE TYPE Stato AS ENUM ('Aperta', 'Chiusa');

CREATE DOMAIN IntGZ AS INT CHECK (VALUE > 0);