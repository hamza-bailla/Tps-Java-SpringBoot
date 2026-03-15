
CREATE DATABASE IF NOT EXISTS DB_MVC_CAT
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE DB_MVC_CAT;

CREATE USER IF NOT EXISTS 'ProductUser'@'localhost' IDENTIFIED BY '1234';
GRANT ALL PRIVILEGES ON DB_MVC_CAT.* TO 'ProductUser'@'localhost';
FLUSH PRIVILEGES;


CREATE TABLE IF NOT EXISTS produits (
    ID_PRODUIT  INT          NOT NULL AUTO_INCREMENT,
    NOM_PRODUIT VARCHAR(255) NOT NULL,
    prix        DOUBLE,
    PRIMARY KEY (ID_PRODUIT)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4;


INSERT INTO produits (NOM_PRODUIT, prix) VALUES
    ('Ordinateur portable', 8999.99),
    ('Souris sans fil',      149.99),
    ('Clavier mécanique',    399.00),
    ('Écran 27 pouces',     2499.99),
    ('Casque audio',         699.00);

-- 5. Vérification
SELECT * FROM produits;
