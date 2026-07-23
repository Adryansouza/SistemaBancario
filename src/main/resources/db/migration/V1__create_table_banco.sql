CREATE TABLE cliente
(
    id           BIGINT AUTO_INCREMENT PRIMARY KEY,
    tipo_cliente VARCHAR(20)  NOT NULL,
    nome         VARCHAR(150) NOT NULL,
    documento    VARCHAR(20)  NOT NULL UNIQUE,
    telefone     VARCHAR(20),
    endereco     VARCHAR(100)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;