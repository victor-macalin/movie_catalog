package com.dev.victor.movie_catalog.repository;

import com.dev.victor.movie_catalog.model.MovieModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RestController;

@Repository
public interface MovieRepository extends JpaRepository<MovieModel, Long> {
}
