package com.mvlb.libremovie.service;

import com.mvlb.libremovie.entity.Movie;
import com.mvlb.libremovie.entity.User;
import com.mvlb.libremovie.repository.MovieRepository;
import com.mvlb.libremovie.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class MovieService {

    private final MovieRepository movieRepository;
    private final UserRepository userRepository;

    public MovieService(MovieRepository movieRepository,
                        UserRepository userRepository) {
        this.movieRepository = movieRepository;
        this.userRepository = userRepository;
    }

    private User getUser(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "User not found"));
    }

    public Page<Movie> getPaginatedMovies(
            int page, int size, String username) {

        User user = getUser(username);

        return movieRepository.findByUser(
                user, PageRequest.of(Math.max(page, 1) - 1, size));
    }

    public List<Movie> searchMovies(String keyword, String username) {
        return movieRepository.findByUserAndTitleContainingIgnoreCase(
                getUser(username), keyword);
    }

    public Movie getMovieById(Long id, String username) {
        return movieRepository.findByIdAndUser(id, getUser(username))
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Movie not found"));
    }

    @Transactional
    public void createMovie(Movie input, String username) {
        Movie movie = new Movie();

        movie.setTitle(input.getTitle());
        movie.setGenre(input.getGenre());
        movie.setDirector(input.getDirector());
        movie.setYear(input.getYear());
        movie.setUser(getUser(username));

        movieRepository.save(movie);
    }

    @Transactional
    public void updateMovie(Long id, Movie input, String username) {
        Movie movie = getMovieById(id, username);

        movie.setTitle(input.getTitle());
        movie.setGenre(input.getGenre());
        movie.setDirector(input.getDirector());
        movie.setYear(input.getYear());

        movieRepository.save(movie);
    }

    @Transactional
    public void deleteMovie(Long id, String username) {
        Movie movie = getMovieById(id, username);
        movieRepository.delete(movie);
    }
}