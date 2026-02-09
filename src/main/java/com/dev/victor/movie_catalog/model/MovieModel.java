package com.dev.victor.movie_catalog.model;

import com.dev.victor.movie_catalog.model.genero.Generos;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "tb_movie")
public class MovieModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    private int anoLancamento;

    @Enumerated(EnumType.STRING)
    private Generos generos;

}


