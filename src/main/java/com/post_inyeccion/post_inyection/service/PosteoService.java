package com.post_inyeccion.post_inyection.service;

import com.post_inyeccion.post_inyection.model.Comentario;
import com.post_inyeccion.post_inyection.model.Posteo;
import com.post_inyeccion.post_inyection.repository.IAutorRepository;
import com.post_inyeccion.post_inyection.repository.IPosteoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class PosteoService {

    private final IPosteoRepository posteoRepository;
    private final IAutorRepository autorRepository;

    public PosteoService(IPosteoRepository posteoRepository,
                         IAutorRepository autorRepository) {
        this.posteoRepository = posteoRepository;
        this.autorRepository = autorRepository;
    }

    @Transactional(readOnly = true)
    public List<Posteo> obtenerTodos() {
        return posteoRepository.findAll();
    }


    @Transactional(readOnly = true)
    public Optional<Posteo> obtenerPorId(Long id) {
        Posteo posteo = posteoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Posteo no encontrado"));


        posteo.getComments().size();
        posteo.getAutor().getNombre();

        return Optional.of(posteo);
    }


    public Posteo guardarPost(Posteo posteo) {
        return posteoRepository.save(posteo);
    }


    @Transactional
    public Posteo agregarComentario(Long posteoId, Comentario comentario) {

        Posteo posteo = posteoRepository.findById(posteoId)
                .orElseThrow(() -> new RuntimeException("Posteo no encontrado"));


        comentario.setPosteo(posteo);
        posteo.getComments().add(comentario);

        return posteoRepository.save(posteo);
    }
}
