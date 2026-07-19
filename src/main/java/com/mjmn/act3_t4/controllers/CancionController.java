package com.mjmn.act3_t4.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.mjmn.act3_t4.models.Cancion;
import com.mjmn.act3_t4.services.ArtistaService;
import com.mjmn.act3_t4.services.CancionService;

@Controller
@RequestMapping("/canciones")
public class CancionController {

    @Autowired
    private CancionService cancionService;

    @Autowired
    private ArtistaService artistaService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("canciones", cancionService.listarTodas());
        return "canciones/index";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("cancion", new Cancion());
        model.addAttribute("artistas", artistaService.listarTodos());
        return "canciones/form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Cancion cancion) {
        cancionService.guardar(cancion);
        return "redirect:/canciones";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        model.addAttribute("cancion", cancionService.obtenerPorId(id));
        model.addAttribute("artistas", artistaService.listarTodos());
        return "canciones/form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        cancionService.eliminar(id);
        return "redirect:/canciones";
    }

}