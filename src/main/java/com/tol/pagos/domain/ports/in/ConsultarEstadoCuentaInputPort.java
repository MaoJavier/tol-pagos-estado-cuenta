package com.tol.pagos.domain.ports.in;

import com.tol.pagos.domain.model.EstadoCuenta;

public interface ConsultarEstadoCuentaInputPort {

    EstadoCuenta consultarEstadoCuenta(String codigoCatastral, String documento);
}