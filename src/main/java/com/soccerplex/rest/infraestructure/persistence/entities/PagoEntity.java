package com.soccerplex.rest.infraestructure.persistence.entities;

import com.soccerplex.rest.domain.model.Pago;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "pago")
@Data
public class PagoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long reservaId;
    private Double monto;
    private String codigoAprobacion;
    private String metodo;
    private String estado;
    private LocalDateTime fechaRegistro;

    public static PagoEntity fromDomain(Pago p) {
        PagoEntity e = new PagoEntity();
        e.setId(p.getId());
        e.setReservaId(p.getReservaId());
        e.setMonto(p.getMonto());
        e.setCodigoAprobacion(p.getCodigoAprobacion());
        e.setMetodo(p.getMetodo());
        e.setEstado(p.getEstado());
        e.setFechaRegistro(p.getFechaRegistro());
        return e;
    }

    public Pago toDomain() {
        Pago p = new Pago();
        p.setId(id);
        p.setReservaId(reservaId);
        p.setMonto(monto);
        p.setCodigoAprobacion(codigoAprobacion);
        p.setMetodo(metodo);
        p.setEstado(estado);
        p.setFechaRegistro(fechaRegistro);
        return p;
    }
}
