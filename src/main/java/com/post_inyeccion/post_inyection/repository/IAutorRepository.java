package com.post_inyeccion.post_inyection.repository;

import com.post_inyeccion.post_inyection.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IAutorRepository extends JpaRepository<Autor, Long> {
}
