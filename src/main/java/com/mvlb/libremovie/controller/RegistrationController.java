package com.mvlb.libremovie.controller;

import com.mvlb.libremovie.entity.User;
import com.mvlb.libremovie.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class RegistrationController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public RegistrationController(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/signup")
    public String signupForm(Model model) {
        model.addAttribute("user", new User());
        return "signup";
    }

    @PostMapping("/signup")
    public String signupSubmit(@ModelAttribute User input) {

        if (input.getUsername() == null
                || input.getUsername().isBlank()
                || input.getFullName() == null
                || input.getFullName().isBlank()
                || input.getEmail() == null
                || input.getEmail().isBlank()
                || input.getPassword() == null
                || input.getPassword().length() < 8
                || input.getPassword().getBytes(
                    java.nio.charset.StandardCharsets.UTF_8).length > 72) {

            return "redirect:/signup?error=invalid_input";
        }

        String username = input.getUsername().trim();

        if (userRepository.findByUsername(username).isPresent()) {
            return "redirect:/login?error=already_registered";
        }

        User user = new User();

        user.setUsername(username);
        user.setFullName(input.getFullName().trim());
        user.setEmail(input.getEmail().trim());
        user.setPassword(passwordEncoder.encode(input.getPassword()));
        user.setRole("USER");

        userRepository.save(user);

        return "redirect:/login?registered=true";
    }
}