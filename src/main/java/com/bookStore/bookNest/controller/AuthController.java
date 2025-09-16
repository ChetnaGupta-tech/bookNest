//package com.bookStore.bookNest.controller;
//
//import com.bookStore.bookNest.model.User;
//import com.bookStore.bookNest.repository.UserRepository;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.Optional;
//
//@RestController
//@RequestMapping("/api/users")
//@CrossOrigin(origins = "http://localhost:5173")
//public class AuthController {
//
//    private final UserRepository userRepository;
//
//    public AuthController(UserRepository userRepository) {
//        this.userRepository = userRepository;
//    }
//
//    @PostMapping("/register")
//    public ResponseEntity<?> register(@RequestBody User user) {
//        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
//            return ResponseEntity.badRequest().body("Email already exists");
//        }
//        return ResponseEntity.ok(userRepository.save(user));
//    }
//
//    @PostMapping("/login")
//    public ResponseEntity<?> login(@RequestBody User loginRequest) {
//        Optional<User> user = userRepository.findByEmail(loginRequest.getEmail());
//        if (user.isPresent() && user.get().getPassword().equals(loginRequest.getPassword())) {
//            return ResponseEntity.ok(user.get());
//        }
//        return ResponseEntity.status(401).body("Invalid credentials");
//    }
//}
