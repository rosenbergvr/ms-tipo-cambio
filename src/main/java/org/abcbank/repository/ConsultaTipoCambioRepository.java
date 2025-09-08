package org.abcbank.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import org.abcbank.model.ConsultaTipoCambio;

import java.time.LocalDateTime;

@ApplicationScoped
public class ConsultaTipoCambioRepository implements PanacheRepository<ConsultaTipoCambio> {

    public long contarConsultasHoy(String dni, LocalDateTime desde, LocalDateTime hasta) {
        return find("dni = ?1 and fechaConsulta between ?2 and ?3", dni, desde, hasta)
                .count();
    }
}
