package com.tol.pagos.adapters.in.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tol.pagos.adapters.out.persistence.exception.DataAccessException;
import com.tol.pagos.domain.exception.BusinessException;
import com.tol.pagos.domain.model.EstadoCuenta;
import com.tol.pagos.domain.ports.in.ConsultarEstadoCuentaInputPort;
import com.tol.pagos.config.ApplicationConfig;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

@WebServlet("/estado-cuenta")
public class EstadoCuentaServlet extends HttpServlet {

    private static final Logger logger =
            Logger.getLogger(EstadoCuentaServlet.class.getName());

    private ConsultarEstadoCuentaInputPort inputPort;
    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public void init() {
        this.inputPort = ApplicationConfig.buildUseCase();
        logger.info("EstadoCuentaServlet inicializado correctamente");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        resp.setContentType("application/json");

        String codigo = req.getParameter("codigo");
        String documento = req.getParameter("documento");

        logger.info("Request recibido - codigo: " + codigo + ", documento: " + documento);

        try {
            EstadoCuenta resultado =
                    inputPort.consultarEstadoCuenta(codigo, documento);

            resp.setStatus(HttpServletResponse.SC_OK);
            resp.getWriter().write(mapper.writeValueAsString(resultado));

        } catch (BusinessException e) {

            logger.warning("BusinessException: " + e.getMessage());
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            writeError(resp, e.getMessage());

        } catch (DataAccessException e) {

            logger.log(Level.SEVERE, "Error de base de datos", e);
            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            writeError(resp, "Error interno del sistema");

        } catch (Exception e) {

            logger.log(Level.SEVERE, "Error inesperado en servlet", e);

            e.printStackTrace();

            resp.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            writeError(resp, "Error inesperado");
        }
    }

    private void writeError(HttpServletResponse resp, String message) throws IOException {
        resp.getWriter().write("{\"error\":\"" + message + "\"}");
    }
}