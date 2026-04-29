package com.tol.pagos.config;

import com.tol.pagos.adapters.out.persistence.JdbcConnectionProvider;
import com.tol.pagos.adapters.out.persistence.PostgresEstadoCuentaAdapter;
import com.tol.pagos.application.usecase.ConsultarEstadoCuentaService;
import com.tol.pagos.domain.ports.in.ConsultarEstadoCuentaInputPort;
import com.tol.pagos.domain.ports.out.EstadoCuentaOutputPort;

public class ApplicationConfig {

    public static ConsultarEstadoCuentaInputPort buildUseCase() {

        JdbcConnectionProvider connectionProvider = new JdbcConnectionProvider();

        EstadoCuentaOutputPort outputPort =
                new PostgresEstadoCuentaAdapter(connectionProvider);


        return new ConsultarEstadoCuentaService(outputPort);
    }
}