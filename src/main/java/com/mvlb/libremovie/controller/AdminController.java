package com.mvlb.libremovie.controller;

import com.mvlb.libremovie.entity.Movie;
import com.mvlb.libremovie.entity.User;
import com.mvlb.libremovie.repository.MovieRepository;
import com.mvlb.libremovie.repository.UserRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final UserRepository userRepository;
    private final MovieRepository movieRepository;

    public AdminController(UserRepository userRepository,
                           MovieRepository movieRepository) {
        this.userRepository = userRepository;
        this.movieRepository = movieRepository;
    }

    @GetMapping("/users")
    public String listUsers(Model model) {
        model.addAttribute("users", userRepository.findAll());
        return "admin_users";
    }

    @PostMapping("/users/delete/{id}")
    public String deleteUser(@PathVariable Long id,
                             Principal principal) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));

        if (user.getUsername().equals(principal.getName())
                || "ADMIN".equals(user.getRole())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Administrator accounts cannot be deleted");
        }

        userRepository.delete(user);

        return "redirect:/admin/users";
    }

    @GetMapping("/users/{id}/movies")
    public String viewUserMovies(@PathVariable Long id,
                                 Model model) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found"));

        model.addAttribute("movies",
                movieRepository.findByUser(
                        user, PageRequest.of(0, 1000)).getContent());

        model.addAttribute("owner", user.getUsername());

        return "admin_movie_view";
    }

    @PostMapping("/movies/delete/{id}")
    public String deleteUserMovie(@PathVariable Long id) {

        Movie movie = movieRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Movie not found"));

        Long ownerId = movie.getUser().getId();

        movieRepository.delete(movie);

        return "redirect:/admin/users/" + ownerId + "/movies";
    }
}