package com.dev.victor.movie_catalog.mapper;

import com.dev.victor.movie_catalog.dto.MovieDto;
import com.dev.victor.movie_catalog.model.MovieModel;
import org.springframework.stereotype.Component;

@Component
public class MovieMapper {
    public MovieModel toEntity (MovieDto movieDto) {
        MovieModel movieModel = new MovieModel();
        movieModel.setId(movieDto.getId());
        movieModel.setGeneros(movieDto.getGeneros());
        movieModel.setTitulo(movieDto.getTitulo());
        movieModel.setAnoLancamento(movieDto.getAnoLancamento());
        return movieModel;
    }

    public MovieDto toDto  ( MovieModel movieModel) {
        MovieDto movieDto = new MovieDto();
        movieDto.setId(movieModel.getId());
        movieDto.setTitulo(movieModel.getTitulo());
        movieDto.setGeneros(movieModel.getGeneros());
        movieDto.setAnoLancamento(movieModel.getAnoLancamento());
        return movieDto;
    }


}
