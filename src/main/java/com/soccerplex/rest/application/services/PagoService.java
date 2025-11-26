package com.soccerplex.rest.application.services;

import com.soccerplex.rest.domain.model.Pago;
import com.soccerplex.rest.domain.model.Reserva;
import com.soccerplex.rest.domain.repository.PagoRepository;
import com.soccerplex.rest.domain.repository.ReservaRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PagoService {

    private final PagoRepository pagoRepository;
    private final ReservaRepository reservaRepository;

    /**
     * Registra un pago aprobado y marca la reserva como PAGADO.
     */
    public Pago registrarPago(Pago pago) {

        // 1. Verificar que la reserva exista
        Reserva reserva = reservaRepository.findById(pago.getReservaId())
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada"));

        // 2. Guardar pago con fecha y estado final
        pago.setFechaRegistro(LocalDateTime.now());
        pago.setEstado("PAGADO");     // 🔥 Estado final aprobado
        Pago guardado = pagoRepository.save(pago);

        // 3. Actualizar estado de la reserva
        reserva.setEstado("PAGADO");   // 🔥 Cambiamos reserva a estado PAGADO
        reservaRepository.save(reserva);

        return guardado;
    }
}
