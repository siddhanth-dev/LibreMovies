package com.mvlb.libremovie.controller;

import com.mvlb.libremovie.entity.Movie;
import com.mvlb.libremovie.service.MovieService;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping("/movies")
public class MovieController {

    private final MovieService service;

    public MovieController(MovieService service) {
        this.service = service;
    }

    @GetMapping("")
    public String listMovies(
            Model model,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(required = false) String keyword,
            Principal principal) {

        String username = principal.getName();
        int pageSize = 5;
        page = Math.max(page, 1);

        if (keyword != null && !keyword.isBlank()) {
            List<Movie> searchResults =
                    service.searchMovies(keyword.trim(), username);

            model.addAttribute("movies", searchResults);
            model.addAttribute("keyword", keyword);
            model.addAttribute("currentPage", 1);
            model.addAttribute("totalPages", 1);
            model.addAttribute("totalItems", searchResults.size());
            model.addAttribute("pageSize", Math.max(searchResults.size(), 1));

        } else {
            Page<Movie> moviePage =
                    service.getPaginatedMovies(page, pageSize, username);

            model.addAttribute("movies", moviePage.getContent());
            model.addAttribute("currentPage", page);
            model.addAttribute("totalPages", moviePage.getTotalPages());
            model.addAttribute("totalItems", moviePage.getTotalElements());
            model.addAttribute("pageSize", pageSize);
        }

        return "movies";
    }

    @GetMapping("/add")
    public String addMovieForm(Model model) {
        model.addAttribute("movie", new Movie());
        return "addmovie";
    }

    @PostMapping("/save")
    public String saveMovie(
            @ModelAttribute Movie movie, Principal principal) {

        service.createMovie(movie, principal.getName());
        return "redirect:/movies";
    }

    @GetMapping("/edit/{id}")
    public String editMovieForm(
            @PathVariable Long id, Model model, Principal principal) {

        Movie movie = service.getMovieById(id, principal.getName());
        model.addAttribute("movie", movie);
        return "editmovie";
    }

    @PostMapping("/update/{id}")
    public String updateMovie(
            @PathVariable Long id,
            @ModelAttribute Movie movie,
            Principal principal) {

        service.updateMovie(id, movie, principal.getName());
        return "redirect:/movies";
    }

    @PostMapping("/delete/{id}")
    public String deleteMovie(
            @PathVariable Long id, Principal principal) {

        service.deleteMovie(id, principal.getName());
        return "redirect:/movies";
    }
}