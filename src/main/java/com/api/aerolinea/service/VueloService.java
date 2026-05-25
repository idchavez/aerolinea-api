package com.api.aerolinea.service;

import com.api.aerolinea.model.Vuelo;
import com.api.aerolinea.repository.VueloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VueloService {

    private final VueloRepository vueloRepository;

    @Autowired
    public VueloService(VueloRepository vueloRepository) {
        this.vueloRepository = vueloRepository;
    }

    public List<Vuelo> findAll() {
        return vueloRepository.findAll();
    }

    public Vuelo findById(Long id) {
        return vueloRepository.findById(id).orElse(null);
    }

    public Vuelo save(Vuelo vuelo) {
        return vueloRepository.save(vuelo);
    }

    public Vuelo update(Long id, Vuelo data) {
        Vuelo vueloActual = vueloRepository.findById(id).orElse(null);
        if(vueloActual == null) return null;

        vueloActual.setOrigen(data.getOrigen());
        vueloActual.setDestino(data.getDestino());
        vueloActual.setFechaHora(data.getFechaHora());
        vueloActual.setEstado(data.getEstado());
        return vueloRepository.save(vueloActual);
    }

    public void delete(Long id) {
        vueloRepository.deleteById(id);
    }
}
