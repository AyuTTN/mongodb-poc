package com.ayush.mongodbdemo.controller;

import com.ayush.mongodbdemo.entity.Movie;
import com.ayush.mongodbdemo.service.MovieService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/movies")
@Slf4j
public class MovieController {
    private  final MovieService movieService;

    @PostMapping("/add")
    public ResponseEntity<String> addMovie(@RequestBody Movie movie) {
        log.info("Received request to add movie: {}", movie.getTitle());
        return movieService.saveMovie(movie);
    }
}
