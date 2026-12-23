package com.sabarinathan.Project_A_Backend.controller;

import com.sabarinathan.Project_A_Backend.model.User;
import com.sabarinathan.Project_A_Backend.service.LoginService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/")
public class HomeController {

    private final LoginService loginService;

    public HomeController(LoginService loginService) {
        this.loginService = loginService;
    }

    @GetMapping("/")
    public String greet() {
        return "Hello Home Page";
    }

    @PostMapping("/api/register")
    public ResponseEntity<String> register(@RequestBody User user) {
        if (user.getEmail() == null || user.getEmail().isBlank()
                || user.getPassword() == null || user.getPassword().isBlank()) {
            return ResponseEntity.badRequest().body("Email and password are required");
        }

        boolean created = loginService.register(user.getEmail(), user.getPassword());
        if (!created) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Email already exists");
        }

        return ResponseEntity.status(HttpStatus.CREATED).body("User registered");
    }

    @GetMapping("/api/user")
    public ResponseEntity<Integer> loginDetails(@RequestParam String email, @RequestParam String password) {
        Integer result = loginService.login(email, password);
        if (result == 1) {
            return ResponseEntity.ok(result);
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(result);
    }
}
