package com.tol.pagos.domain.ports.out;

import com.tol.pagos.domain.model.EstadoCuenta;

public interface EstadoCuentaOutputPort {

    EstadoCuenta obtenerEstadoCuenta(String codigoCatastral, String documento);
}