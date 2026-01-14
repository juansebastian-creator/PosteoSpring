package com.post_inyeccion.post_inyection.controller;

import com.post_inyeccion.post_inyection.model.Autor;
import com.post_inyeccion.post_inyection.service.IAutorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/autores")
public class AutorController {

    private final IAutorService autorService;

    public AutorController(IAutorService autorService) {
        this.autorService = autorService;
    }

    @GetMapping
    public List<Autor> listarAutores() {
        return autorService.obtenerTodos();
    }

    @PostMapping("/crear")
    public Autor crearAutor(@RequestBody Autor autor) {
        return autorService.guardarAutor(autor);
    }

    @GetMapping("/{id}")
    public Autor obtenerAutor(@PathVariable Long id) {
        return autorService.obtenerPorId(id)
                .orElseThrow(() -> new RuntimeException("Autor no encontrado"));
    }
}
