CREATE TABLE Destinatazione(
    id SERIAL PRIMARY KEY,
    citta VARCHAR NOT NULL
);

CREATE TABLE Spedizione(
    id SERIAL PRIMARY KEY,
    stato Stato NOT NULL,

    destinazione int NOT NULL,
    Foreign Key (destinazione) 
        REFERENCES Destinatazione(id)
);

CREATE TABLE Collo(
    id SERIAL PRIMARY KEY,
    descrizione VARCHAR NOT NULL,
    peso IntGZ NOT NULL,

    spedizione int NOT NULL,
    Foreign Key (spedizione) 
        REFERENCES Spedizione(id)
);

ALTER TABLE Destinatazione RENAME TO destinazione