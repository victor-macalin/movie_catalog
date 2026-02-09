package com.dev.victor.movie_catalog.repository;

import com.dev.victor.movie_catalog.model.MovieModel;
import com.dev.victor.movie_catalog.model.genero.Generos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Repository
public interface MovieRepository extends JpaRepository<MovieModel, Long> {
    List<MovieModel> findByTituloContainingIgnoreCase(String titulo);
    List<MovieModel> findByGeneros(Generos genero);
    List<MovieModel> findByAnoLancamento(int anoLancamento);

}
