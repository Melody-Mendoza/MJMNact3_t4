package com.mjmn.act3_t4.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mjmn.act3_t4.models.Artista;
import com.mjmn.act3_t4.repositories.ArtistaRepository;

@Service
public class ArtistaService {

    @Autowired
    private ArtistaRepository repository;

    public List<Artista> listarTodos() {
        return repository.findAll();
    }

    public Artista guardar(Artista artista) {
        return repository.save(artista);
    }

    public Artista obtenerPorId(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        repository.deleteById(id);
    }

}