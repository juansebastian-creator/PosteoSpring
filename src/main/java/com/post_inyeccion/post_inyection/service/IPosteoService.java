package com.post_inyeccion.post_inyection.service;

import com.post_inyeccion.post_inyection.model.Autor;
import com.post_inyeccion.post_inyection.model.Comentario;
import com.post_inyeccion.post_inyection.model.Posteo;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface IPosteoService {
    List<Posteo> obtenerTodos();

    Optional<Posteo> obtenerPorId(Long id);

    Posteo guardarPersona(Posteo posteos);

    Posteo agregarMascota(Long posteoId, Comentario Comentarios);

    Posteo asignarAutor(Long posteoId, Long autorId);
    Set<Autor> obtenerAutoresDePosteo(Long posteoId);

}
}
