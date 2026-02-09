package com.testlangbend;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class TestLangController {

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody Map<String, String> payload) {
        System.out.println("Received login POST: " + payload);
        String username = payload.get("username");
        String password = payload.get("password");

        if ("admin".equals(username) && "1234".equals(password)) {
            return ResponseEntity.ok()
                    .header("Content-Type", "application/json")
                    .body(Map.of("token", "abc123"));
        } else {
            return ResponseEntity.status(401)
                    .header("Content-Type", "application/json")
                    .body(Map.of("error", "Invalid credentials"));
        }
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<Map<String, Object>> getUser(@PathVariable int id) {
        System.out.println("Received GET /users/" + id);

        return ResponseEntity.ok()
                .header("Content-Type", "application/json")
                .body(Map.of(
                        "id", id,
                        "name", "User" + id
                ));
    }

    @PutMapping("/users/{id}")
    public ResponseEntity<Map<String, Object>> updateUser(
            @PathVariable int id,
            @RequestBody Map<String, String> payload) {

        System.out.println("Received PUT /users/" + id + " with payload: " + payload);

        String role = payload.getOrDefault("role", "USER");

        return ResponseEntity.ok()
                .header("Content-Type", "application/json")
                .header("X-App", "TestLangDemo")
                .body(Map.of(
                        "updated", true,
                        "role", role
                ));
    }

    // Optional health/status endpoint
    @GetMapping("/status")
    public ResponseEntity<String> status() {
        return ResponseEntity.ok("OK");
    }
}
