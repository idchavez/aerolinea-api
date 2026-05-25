package com.api.aerolinea.service;

import com.api.aerolinea.model.Pasajero;
import com.api.aerolinea.repository.PasajeroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PasajeroService {

    private final PasajeroRepository pasajeroRepository;

    @Autowired
    public PasajeroService(PasajeroRepository pasajeroRepository) {
        this.pasajeroRepository = pasajeroRepository;
    }

    public List<Pasajero> findAll() {
        return pasajeroRepository.findAll();
    }

    public Pasajero findById(Long id) {
        return pasajeroRepository.findById(id).orElse(null);
    }

    public Pasajero save(Pasajero pasajero) {
        return pasajeroRepository.save(pasajero);
    }

    public Pasajero update(Long id, Pasajero data) {
        Pasajero pasajeroActual = pasajeroRepository.findById(id).orElse(null);
        if (pasajeroActual == null) return null;
        pasajeroActual.setNombre(data.getNombre());
        pasajeroActual.setApellido(data.getApellido());
        pasajeroActual.setDocumento(data.getDocumento());
        pasajeroActual.setEmail(data.getEmail());
        return pasajeroRepository.save(pasajeroActual);
    }

    public void delete(Long id) {
        pasajeroRepository.deleteById(id);
    }
}
