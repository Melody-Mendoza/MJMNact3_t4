package com.mjmn.act3_t4.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.mjmn.act3_t4.models.Artista;
import com.mjmn.act3_t4.services.ArtistaService;

@Controller
@RequestMapping("/artistas")
public class ArtistaController {

    @Autowired
    private ArtistaService service;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("artistas", service.listarTodos());
        return "artistas/index";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("artista", new Artista());
        return "artistas/form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Artista artista) {
        service.guardar(artista);
        return "redirect:/artistas";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        model.addAttribute("artista", service.obtenerPorId(id));
        return "artistas/form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        service.eliminar(id);
        return "redirect:/artistas";
    }
}