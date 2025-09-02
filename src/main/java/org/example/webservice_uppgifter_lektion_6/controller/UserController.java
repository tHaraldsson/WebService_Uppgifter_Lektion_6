package org.example.webservice_uppgifter_lektion_6.controller;

import org.example.webservice_uppgifter_lektion_6.model.User;
import org.example.webservice_uppgifter_lektion_6.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    UserRepository userRepository;

    @GetMapping()
    public ResponseEntity<List<User>> getAllUsers() {

        List<User> userList = userRepository.findAll();

        if (userList.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(userList);
    }

    @PostMapping()
    public ResponseEntity<User> createUser(@RequestBody User user) {

        return ResponseEntity.status(201).body(userRepository.save(user));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Long id, @RequestBody User user) {

        return userRepository.findById(id).map(existingUser -> {
            if (user.getUsername() == null) {
                return ResponseEntity.badRequest().body("Användarnamnet finne ej!");
            }
            if (user.getPassword() == null) {
                return ResponseEntity.badRequest().body("Lösenordet finne ej!");
            }

            existingUser.setUsername(user.getUsername());
            existingUser.setPassword(user.getPassword());
            existingUser.setEnabled(user.isEnabled());
            return ResponseEntity.ok(userRepository.save(existingUser));
        }).orElse(ResponseEntity.notFound().build());
    }
}
