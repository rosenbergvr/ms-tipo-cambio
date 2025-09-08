package org.abcbank.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.abcbank.client.TipoCambioApiClient;
import org.abcbank.client.TipoCambioResponse;
import org.abcbank.model.ConsultaTipoCambio;
import org.abcbank.repository.ConsultaTipoCambioRepository;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.time.LocalDate;
import java.time.LocalDateTime;

@ApplicationScoped
public class TipoCambioService {

    private static final int LIMITE_CONSULTAS = 10;

    @Inject
    ConsultaTipoCambioRepository consultaTipoCambioRepository;

    @Inject
    @RestClient
    TipoCambioApiClient tipoCambioApiClient;

    @Transactional
    public TipoCambioResponse consultarTipoCambio(String dni) {
        LocalDate hoy = LocalDate.now();
        LocalDateTime desde = hoy.atStartOfDay();
        LocalDateTime hasta = hoy.plusDays(1).atStartOfDay();

        long consultasHoy = consultaTipoCambioRepository.contarConsultasHoy(dni, desde, hasta);

        if (consultasHoy >= LIMITE_CONSULTAS) {
            throw new RuntimeException("Ha superado el límite de consultas diarias");
        }

        TipoCambioResponse response = tipoCambioApiClient.obtenerTipoCambio();

        ConsultaTipoCambio consulta = new ConsultaTipoCambio();
        consulta.dni = dni;
        consulta.fechaConsulta = LocalDateTime.now();
        consultaTipoCambioRepository.persist(consulta);

        return response;
    }
}
