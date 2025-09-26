package com.ayush.mongodbdemo.service;

import com.ayush.mongodbdemo.entity.Movie;
import com.ayush.mongodbdemo.repo.MovieRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class MovieService {
    private  final MovieRepo movieRepo;

    public ResponseEntity<String> saveMovie(Movie movie) {
        log.info("Received request to save movie: {}", movie.getTitle());
        movieRepo.save(movie);
        log.info("Movie saved successfully: {}", movie.getTitle());
        return ResponseEntity.ok("Movie saved successfully");
    }
}
