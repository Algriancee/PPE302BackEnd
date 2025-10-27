package com.ppe._2.Services;





import com.ppe._2.Config.jwtService;
import com.ppe._2.Controllers.AuthenticationRequest;
import com.ppe._2.Controllers.AuthenticationResponse;
import com.ppe._2.Controllers.RegisterRequest;
import com.ppe._2.Models.Role;
import com.ppe._2.Models.User;
import com.ppe._2.Repository.UserRepository;
import io.jsonwebtoken.Jwts;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthenticationService {
    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final jwtService jwtService;
    private final AuthenticationManager authenticationManager;



    public AuthenticationResponse register(RegisterRequest request) {
        var user =  User.builder()
          .role(request.getRole())
          .password(passwordEncoder.encode(request.getPassword()))
          .email(request.getEmail())
          .prenoms(request.getPrenom())
          .nom(request.getNom())
         .build();
        repository.save(user);
        var jwtToken = jwtService.generateToken(user);
        return AuthenticationResponse.builder()
                .token(jwtToken)
                .role(user.getRole().name())
                .build();
    }

    public AuthenticationResponse authenticate(AuthenticationRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );
        var user = repository.findByEmail(request.getEmail())
                .orElseThrow();
        var jwtToken = jwtService.generateToken(user);
        return AuthenticationResponse.builder()
                .token(jwtToken)
                .role(user.getRole().name())
                .build();


    }

    public User getUserById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Récupérer tous les élèves
    public List<User> getAllEleves() {
        return repository.findByRole(Role.valueOf("ELEVE"));
    }
    public List<User> getAllParents() {
        return repository.findByRole(Role.valueOf("PARENT"));
    }
    public List<User> getAllEnseignants() {
        return repository.findByRole(Role.valueOf("ENSEIGNANT"));
    }
    public List<User> getAllUsers() { return repository.findAll();
    }
    public void deleteUser(Long id) {repository.deleteById(id);
    }

}
