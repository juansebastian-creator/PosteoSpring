package com.post_inyeccion.post_inyection.service;

import com.post_inyeccion.post_inyection.model.Autor;
import com.post_inyeccion.post_inyection.repository.IAutorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class AutorService implements IAutorService {

    private final IAutorRepository autorRepository;

    public AutorService(IAutorRepository autorRepository) {
        this.autorRepository = autorRepository;
    }

    @Transactional(readOnly = true)
    @Override
    public List<Autor> obtenerTodos() {
        return autorRepository.findAll();
    }

    @Transactional(readOnly = true)
    @Override
    public Optional<Autor> obtenerPorId(Long id) {
        Autor autor = autorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Autor no encontrado"));
        autor.getPosteos().size();
        return Optional.of(autor);
    }

    @Override
    public Autor guardarAutor(Autor autor) {
        return autorRepository.save(autor);
    }
}
