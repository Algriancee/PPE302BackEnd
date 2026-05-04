package com.ppe._2.Controllers;




import com.ppe._2.Models.User;
import com.ppe._2.Services.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthenticationController {

    private final AuthenticationService service;

    @PostMapping("/register")
    public ResponseEntity<AuthenticationResponse> register(
            @RequestBody RegisterRequest request
    ) {
        return ResponseEntity.ok(service.register(request));
    }

    @PostMapping("/authenticate")
    public ResponseEntity<AuthenticationResponse> authenticate(
            @RequestBody AuthenticationRequest request
    ) {
        return ResponseEntity.ok(service.authenticate(request));
    }

    @GetMapping("/joueurs")
    public List<User> getAllJoueurs() {
        return service.getAllJoueurs();
    }

    @GetMapping("/agents")
    public List<User> getAllAgents() {
        return service.getAllAgents();
    }
    /*
    @GetMapping("/Enseignants")
    public List<User> getAllEnseignants() {
        return service.getAllEnseignants();
    }*/

    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(service.getAllUsers());
    }
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        service.deleteUser(id);
    }

    @PostMapping("/activation")
    public ResponseEntity<?> activation(@RequestBody Map<String, String> activation) {
        try {
            service.activation(activation);
            return ResponseEntity.ok(Map.of("message", "Compte activé avec succès"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", e.getMessage()));
        }
    }

    @PostMapping("/admin/create-user")
    public ResponseEntity<?> createUserByAdmin(@RequestBody RegisterRequest request) {
        try {
            AuthenticationResponse response = service.createUserByAdmin(request);
            return ResponseEntity.ok(response); // ← retourne le token et le role
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", e.getMessage()));
        }
    }
    


}
