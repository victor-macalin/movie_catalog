package com.dev.victor.movie_catalog.controller;

import com.dev.victor.movie_catalog.dto.MovieDto;
import com.dev.victor.movie_catalog.model.genero.Generos;
import com.dev.victor.movie_catalog.service.MovieService;
import jakarta.persistence.GeneratedValue;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/movie")
public class MovieController {
   private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @PostMapping("/create")
    public ResponseEntity<MovieDto> create ( @RequestBody MovieDto movieDto) {
      MovieDto created =  movieService.create(movieDto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(created);
    }

    @GetMapping("/read")
    public ResponseEntity<List<MovieDto>> read () {
        List<MovieDto> list = movieService.read();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/readById/{id}")
    public ResponseEntity<MovieDto> readById (@PathVariable Long id){
        MovieDto movieById = movieService.readById(id);
        return ResponseEntity.ok(movieById);
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<MovieDto> updateById (@PathVariable Long id, @RequestBody MovieDto movieDto) {
        MovieDto movieUpdate = movieService.updateById(id, movieDto);
        return ResponseEntity.ok(movieUpdate);
    }
    @DeleteMapping("/deleteById/{id}")
    public ResponseEntity<String> deleteById (@PathVariable Long id){
        movieService.delete(id);
        return ResponseEntity.ok("Filme deletado com sucesso");
    }

    @GetMapping("/filtrByYear/{anoLancamento}")
    public ResponseEntity<List<MovieDto>> filterByYear (@PathVariable int anoLancamento) {
       List<MovieDto> movieDtoYear = movieService.filterByDate(anoLancamento);
       return ResponseEntity.ok(movieDtoYear);
    }
    @GetMapping("/filterByGender")
    public ResponseEntity<List<MovieDto>> filterByGender(@RequestParam Generos genero) {
        List<MovieDto> movieDtoGender = movieService.filterByGender(genero);
        return ResponseEntity.ok(movieDtoGender);
    }

    @GetMapping("/filterByTitle/{titulo}")
    public ResponseEntity<List<MovieDto>> filterByTitle(@PathVariable String titulo) {
        List<MovieDto> movieDtoTitle = movieService.filterBytitle(titulo);
        return ResponseEntity.ok(movieDtoTitle);
    }
}
