package com.tol.pagos.adapters.out.persistence;

import com.tol.pagos.adapters.out.persistence.exception.DataAccessException;
import com.tol.pagos.domain.model.EstadoCuenta;
import com.tol.pagos.domain.ports.out.EstadoCuentaOutputPort;

import java.sql.*;

public class PostgresEstadoCuentaAdapter implements EstadoCuentaOutputPort {

    private final JdbcConnectionProvider connectionProvider;

    public PostgresEstadoCuentaAdapter(JdbcConnectionProvider connectionProvider) {
        this.connectionProvider = connectionProvider;
    }

    @Override
    public EstadoCuenta obtenerEstadoCuenta(String codigo, String documento) {

        String sql = "SELECT nombre, deuda, estado FROM consultar_estado_cuenta(?, ?)";

        try (Connection conn = connectionProvider.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, codigo);
            stmt.setString(2, documento);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                    return new EstadoCuenta(
                            rs.getString("nombre"),
                            rs.getDouble("deuda"),
                            rs.getString("estado")
                    );
                }

                return null;
            }

        } catch (SQLException e) {
            throw new DataAccessException("Error consultando estado de cuenta en BD", e);
        }
    }
}