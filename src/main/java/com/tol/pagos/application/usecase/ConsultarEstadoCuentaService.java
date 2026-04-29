package com.tol.pagos.application.usecase;

import com.tol.pagos.domain.exception.BusinessException;
import com.tol.pagos.domain.model.EstadoCuenta;
import com.tol.pagos.domain.ports.in.ConsultarEstadoCuentaInputPort;
import com.tol.pagos.domain.ports.out.EstadoCuentaOutputPort;

public class ConsultarEstadoCuentaService implements ConsultarEstadoCuentaInputPort {

    private final EstadoCuentaOutputPort outputPort;

    public ConsultarEstadoCuentaService(EstadoCuentaOutputPort outputPort) {
        this.outputPort = outputPort;
    }

    @Override
    public EstadoCuenta consultarEstadoCuenta(String codigo, String documento) {

        if (codigo == null || codigo.isBlank()) {
            throw new BusinessException("El código catastral es obligatorio");
        }

        if (documento == null || documento.isBlank()) {
            throw new BusinessException("El documento es obligatorio");
        }

        EstadoCuenta resultado = outputPort.obtenerEstadoCuenta(codigo, documento);

        if (resultado == null) {
            throw new BusinessException("No se encontró el estado de cuenta");
        }

        return resultado;
    }
}