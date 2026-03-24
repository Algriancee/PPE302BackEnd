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

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthenticationService {
    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final jwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final ValidationService validationService;



    public AuthenticationResponse register(RegisterRequest request) {
        var user =  User.builder()
          .role(request.getRole())
          .password(passwordEncoder.encode(request.getPassword()))
          .email(request.getEmail())
          .telephone(request.getTelephone())
          .dateInscription(request.getDateInscription() != null ? request.getDateInscription() : LocalDate.now())
          //.prenoms(request.getPrenom())
          .nomUtilisateur(request.getNomUtlisateur())
          .build();
        user = repository.save(user);
        this.validationService.enregistrer(user);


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
    public List<User> getAllJoueurs() {
        return repository.findByRole(Role.valueOf("JOUEURS"));
    }
    public List<User> getAllAgents() {
        return repository.findByRole(Role.valueOf("AGENTS"));
    }
    public List<User> getAllAdmin() {
        return repository.findByRole(Role.valueOf("ADMIN"));
    }
    public List<User> getAllUsers() { return repository.findAll();
    }
    public void deleteUser(Long id) {repository.deleteById(id);
    }

    public void activation(Map<String, String> activation) {
        validationService.validerCode(activation);
    }
}
