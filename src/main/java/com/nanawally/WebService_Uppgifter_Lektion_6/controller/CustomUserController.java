package com.nanawally.WebService_Uppgifter_Lektion_6.controller;

import com.nanawally.WebService_Uppgifter_Lektion_6.model.CustomUser;
import com.nanawally.WebService_Uppgifter_Lektion_6.repository.CustomUserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("/")
public class CustomUserController {

    @Autowired
    private final CustomUserRepository customUserRepository;

    public CustomUserController(CustomUserRepository customUserRepository) {
        this.customUserRepository = customUserRepository;
    }

    @GetMapping("/users")
    public ResponseEntity<List<CustomUser>> getAllUsers() {
        List<CustomUser> userList = customUserRepository.findAll();
        if (userList.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(userList);
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<CustomUser> getUserById(@PathVariable long id) {
        CustomUser user = customUserRepository.findById(id).orElse(null);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(user);
    }

    @PutMapping("/newuser")
    public ResponseEntity<?> createNewUser(
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam(required = false, defaultValue = "false") boolean isEnabled
    ) {
        if (username == null || username.trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Username is required.");
        }

        if (password == null || password.trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Password is required.");
        }

        if (!customUserRepository.findByUsername(username).isEmpty()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Username already exists.");
        }

        CustomUser newUser = new CustomUser();
        newUser.setUsername(username);
        newUser.setPassword(password);
        newUser.setEnabled(isEnabled);

        customUserRepository.save(newUser);
        return ResponseEntity.status(HttpStatus.CREATED).body(newUser);
    }
}
