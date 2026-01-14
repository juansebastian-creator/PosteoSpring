package com.post_inyeccion.post_inyection.controller;

import com.post_inyeccion.post_inyection.model.Comentario;
import com.post_inyeccion.post_inyection.model.Posteo;
import com.post_inyeccion.post_inyection.service.IPosteoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posteos")
public class PosteoController {

    private final IPosteoService posteoService;

    public PosteoController(IPosteoService posteoService) {
        this.posteoService = posteoService;
    }

    @GetMapping
    public List<Posteo> listaPosteos() {
        return posteoService.obtenerTodos();
    }

    @PostMapping("/crear")
    public Posteo crearPost(@RequestBody Posteo posteo) {
        return posteoService.guardarPost(posteo);
    }

    @GetMapping("/{id}")
    public Posteo obtenerPost(@PathVariable Long id) {
        return posteoService.obtenerPorId(id)
                .orElseThrow(() -> new RuntimeException("Posteo no encontrado"));
    }

    @PostMapping("/{id}/comentarios")
    public Posteo agregarComentario(
            @PathVariable Long id,
            @RequestBody Comentario comentario) {
        return posteoService.agregarComentario(id, comentario);
    }
}
