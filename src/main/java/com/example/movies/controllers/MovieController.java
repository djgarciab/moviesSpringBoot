package com.example.movies.controllers;
// Controller Gestiona peticiones

import com.example.movies.models.Movie;
import com.example.movies.repositories.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController  // controlador para REST
@RequestMapping("/api/movies") // mapeo de la solicitud
public class MovieController {


    @Autowired  // para evitar la generación repetitiva de objetos cada vez que se usa el controller
    private MovieRepository movieRepository;



    // listar todas las peliculas
    //CrossOrigin para poder hacer peticiones desde otras apps fuera de este proyecto
    @CrossOrigin
    @GetMapping
    public List<Movie> getAllMovies(){
        System.out.println("En get movies: "+ movieRepository.findAll());
        return movieRepository.findAll();
    }

    // obtener una pelicula
    //ResponseEntity para si de pronto no existe la pelicula
    //PathVariable para indicar que se recibe id de la URL
    @CrossOrigin
    @GetMapping("/{id}")
    public ResponseEntity<Movie> getMovieById(@PathVariable Long id) {
        Optional<Movie> movie = movieRepository.findById(id);
        // si lo encuentra responde ok con la movie, si no con un not found
        return movie.map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());
    }

    // crear pelicula
    @CrossOrigin
    @PostMapping
    //RequestBody para indicar que los datos están en el cuerpo de la petición POST
    public ResponseEntity<Movie> createMovie(@RequestBody Movie movie){
        Movie savedMovie= movieRepository.save(movie);
        // en el return se confirma que ha sido creada la pelicula
        return ResponseEntity.status(HttpStatus.CREATED).body(savedMovie);
    }

    // eliminar pelicula
    @CrossOrigin
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMovie(@PathVariable Long id){
        if(!movieRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        movieRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // Actualizar pelicula

    @CrossOrigin
    @PutMapping("/{id}")
    public ResponseEntity<Movie> updateMovie(@PathVariable Long id,@RequestBody Movie updatedMovie){
        if(!movieRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        updatedMovie.setId(id);
        Movie savedMovie = movieRepository.save(updatedMovie);
        return ResponseEntity.ok(savedMovie);
    }

    // votar por una pelicula

    @CrossOrigin
    @GetMapping("/vote/{id}/{rating}")
    public ResponseEntity<Movie> voteMovie(@PathVariable Long id,@PathVariable Double rating){
        if(!movieRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        Optional<Movie>  optional = movieRepository.findById(id);
        Movie movie = optional.get();
        //movie.rating es la puntuacion de la pelicula
        //movie.votes es la media total de puntuación

        double newRating = ((movie.getVotes() * movie.getRating()) + rating) / (movie.getVotes() + 1);
        movie.setVotes(movie.getVotes() + 1);
        movie.setRating(newRating);

        Movie savedMovie = movieRepository.save(movie);

        return ResponseEntity.ok(savedMovie);
    }

}
