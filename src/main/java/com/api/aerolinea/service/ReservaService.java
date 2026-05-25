package com.api.aerolinea.service;

import com.api.aerolinea.dto.ReservaRequestDTO;
import com.api.aerolinea.dto.ReservaResponseDTO;
import com.api.aerolinea.model.Pasajero;
import com.api.aerolinea.model.Reserva;
import com.api.aerolinea.model.Vuelo;
import com.api.aerolinea.repository.PasajeroRepository;
import com.api.aerolinea.repository.ReservaRepository;
import com.api.aerolinea.repository.VueloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReservaService {

    private final ReservaRepository reservaRepository;
    private final PasajeroRepository pasajeroRepository;
    private final VueloRepository vueloRepository;

    @Autowired
    public ReservaService(ReservaRepository reservaRepository, PasajeroRepository pasajeroRepository, VueloRepository vueloRepository) {
        this.reservaRepository = reservaRepository;
        this.pasajeroRepository = pasajeroRepository;
        this.vueloRepository = vueloRepository;
    }

    public List<ReservaResponseDTO> findAll() {
        return reservaRepository.findAll()
                .stream()
                .map(ReservaResponseDTO::desde)
                .collect(Collectors.toList());
    }

    public ReservaResponseDTO findById(Long id) {
        Reserva reserva = reservaRepository.findById(id).orElse(null);
        if (reserva == null)
            return null;
        return ReservaResponseDTO.desde(reserva);
    }

    public ReservaResponseDTO save(ReservaRequestDTO dto) {
        Pasajero pasajero = pasajeroRepository.findById(dto.getPasajeroId()).orElse(null);
        Vuelo vuelo = vueloRepository.findById(dto.getVueloId()).orElse(null);
        Reserva reserva = new Reserva(dto.getFechaReserva(), dto.getClase(), pasajero, vuelo);
        return ReservaResponseDTO.desde(reservaRepository.save(reserva));
    }

    public ReservaResponseDTO update(Long id, ReservaRequestDTO dto) {
        Reserva reservaActual = reservaRepository.findById(id).orElse(null);
        if(reservaActual == null)
            return null;
        reservaActual.setFechaReserva(dto.getFechaReserva());
        reservaActual.setClase(dto.getClase());

        Pasajero pasajero= pasajeroRepository.findById(dto.getPasajeroId()).orElse(null);
        Vuelo vuelo = vueloRepository.findById(dto.getVueloId()).orElse(null);

        if(pasajero == null | vuelo == null)
            return null;

        reservaActual.setPasajero(pasajero);
        reservaActual.setVuelo(vuelo);
        return ReservaResponseDTO.desde(reservaRepository.save(reservaActual));
    }

    public void delete(Long id) {
        reservaRepository.deleteById(id);
    }
}
