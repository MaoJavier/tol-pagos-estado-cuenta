-- =========================================
-- TABLA: contribuyentes
-- =========================================
CREATE TABLE contribuyentes (
    id SERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    documento VARCHAR(50) NOT NULL
);

-- =========================================
-- TABLA: estado_cuenta
-- =========================================
CREATE TABLE estado_cuenta (
    id SERIAL PRIMARY KEY,
    codigo_catastral VARCHAR(50) NOT NULL,
    deuda NUMERIC NOT NULL,
    estado VARCHAR(20) NOT NULL,
    contribuyente_id INT,
    FOREIGN KEY (contribuyente_id) REFERENCES contribuyentes(id)
);

-- =========================================
-- DATOS DE PRUEBA
-- =========================================
INSERT INTO contribuyentes (nombre, documento)
VALUES ('Javier Ortiz', '10001');

INSERT INTO estado_cuenta (codigo_catastral, deuda, estado, contribuyente_id)
VALUES ('12345', 500000, 'EN MORA', 1);

-- =========================================
-- FUNCION: consultar estado de cuenta
-- =========================================
CREATE OR REPLACE FUNCTION consultar_estado_cuenta(
    p_codigo VARCHAR,
    p_documento VARCHAR
)
RETURNS TABLE (
    nombre VARCHAR,
    deuda NUMERIC,
    estado VARCHAR
) AS $$
BEGIN
    RETURN QUERY
    SELECT c.nombre, e.deuda, e.estado
    FROM estado_cuenta e
    INNER JOIN contribuyentes c 
        ON c.id = e.contribuyente_id
    WHERE e.codigo_catastral = p_codigo
      AND c.documento = p_documento;
END;
$$ LANGUAGE plpgsql;