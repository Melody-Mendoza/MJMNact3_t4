
package com.mjmn.act3_t4.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mjmn.act3_t4.models.Cancion;
import com.mjmn.act3_t4.repositories.CancionRepository;

@Service
public class CancionService {

    @Autowired
    private CancionRepository repository;

    public List<Cancion> listarTodas() {
        return repository.findAll();
    }

    public Cancion guardar(Cancion cancion) {
        return repository.save(cancion);
    }

    public Cancion obtenerPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        repository.deleteById(id);
    }

}