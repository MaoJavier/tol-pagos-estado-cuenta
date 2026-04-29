package com.tol.pagos.adapters.out.persistence;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class JdbcConnectionProvider {

    public Connection getConnection() {
        try {
            Class.forName("org.postgresql.Driver"); // 👈 CLAVE

            Properties props = new Properties();
            InputStream input = getClass()
                    .getClassLoader()
                    .getResourceAsStream("application.properties");

            if (input == null) {
                throw new RuntimeException("No se encontró application.properties");
            }

            props.load(input);

            return DriverManager.getConnection(
                    props.getProperty("db.url"),
                    props.getProperty("db.user"),
                    props.getProperty("db.password")
            );

        } catch (Exception e) {
            throw new RuntimeException("Error conectando a BD", e);
        }
    }
}