package com.dev.victor.movie_catalog.service;

import com.dev.victor.movie_catalog.dto.MovieDto;
import com.dev.victor.movie_catalog.mapper.MovieMapper;
import com.dev.victor.movie_catalog.model.MovieModel;
import com.dev.victor.movie_catalog.model.genero.Generos;
import com.dev.victor.movie_catalog.repository.MovieRepository;
import org.springframework.beans.factory.support.ManagedProperties;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class MovieService {

    private final MovieRepository movieRepository;
    private final MovieMapper movieMapper;

    public MovieService(MovieRepository movieRepository, MovieMapper movieMapper) {
        this.movieRepository = movieRepository;
        this.movieMapper = movieMapper;
    }

    public MovieDto create(MovieDto movieDto) {
        MovieModel movieModel = movieMapper.toEntity(movieDto);
        movieModel = movieRepository.save(movieModel);
        return movieMapper.toDto(movieModel);
    }

    public List<MovieDto> read() {
        List<MovieModel> movieModels = movieRepository.findAll();
        return movieRepository.findAll().stream()
                .map(movieMapper::toDto)
                .toList();
    }

    public MovieDto readById(Long id) {
        return movieRepository.findById(id)
                .map(movieMapper::toDto)
                .orElseThrow(() -> new RuntimeException("filme nao encontrado"));
    }

    public MovieDto updateById(Long id, MovieDto movieDto) {
        MovieModel movieModel = movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Filme não encontrado"));

        movieModel.setId(movieDto.getId());
        movieModel.setTitulo(movieDto.getTitulo());
        movieModel.setGeneros(movieDto.getGeneros());
        movieModel.setAnoLancamento(movieDto.getAnoLancamento());

        movieRepository.save(movieModel);
        return movieMapper.toDto(movieModel);
    }

    public void delete(Long id) {
        MovieModel movieModel = movieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("filme não encontrado"));
        movieRepository.delete(movieModel);
    }

    //Filtragens por ano de lancamento
    public List<MovieDto> filterByDate(int dateLancamento) {
        List<MovieModel> movieModelList = movieRepository.findAll();
        return movieModelList.stream()
                .filter(a -> a.getAnoLancamento() == dateLancamento)
                .map(movieMapper::toDto)
                .toList();
    }

    //Filtragem por genero
    public List<MovieDto> filterByGender(Generos genero) {
        List<MovieModel> movieModelList = movieRepository.findAll();
        return movieModelList.stream()
                .filter(a -> a.getGeneros().equals(genero))
                .map(movieMapper::toDto)
                .toList();
    }

    //Filtragem por titulo
    public List<MovieDto> filterBytitle(String titulo) {
        List<MovieModel> movieModelList = movieRepository.findAll();
        return movieModelList.stream()
                .filter(a -> a.getTitulo().equals(titulo))
                .map(movieMapper::toDto)
                .toList();
    }
}
