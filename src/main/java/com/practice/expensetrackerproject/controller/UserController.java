package com.practice.expensetrackerproject.controller;

import com.practice.expensetrackerproject.dto.LoginRequestDTO;
import com.practice.expensetrackerproject.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody LoginRequestDTO dto) {
        try {
            return ResponseEntity.ok(userService.register(dto));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ✅ Login
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequestDTO dto) {
        try {
            return ResponseEntity.ok(userService.login(dto));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ✅ Logout
    @PostMapping("/logout")
    public ResponseEntity<String> logout(@RequestParam String username) {
        try {
            return ResponseEntity.ok(userService.logout(username));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // ✅ Check active
    @GetMapping("/status")
    public ResponseEntity<String> status(@RequestParam String username) {
        boolean active = userService.isUserActive(username);
        if (active) return ResponseEntity.ok("User is active!");
        else return ResponseEntity.badRequest().body("User is not active!");
    }
}
