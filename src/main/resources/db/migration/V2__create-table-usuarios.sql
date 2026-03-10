CREATE TABLE usuarios (
    id          BIGINT          NOT NULL AUTO_INCREMENT,
    login       VARCHAR(100)    NOT NULL UNIQUE,
    clave       VARCHAR(300)    NOT NULL,
    PRIMARY KEY (id)
);

-- Usuario de prueba: password = 123456 (BCrypt)
INSERT INTO usuarios (login, clave)
VALUES ('admin@forohub.com', '$2a$10$Y50UaMFOxteibQEYLrwuHeehHYfcoafCopUazP12.rqB41bsolF5.');