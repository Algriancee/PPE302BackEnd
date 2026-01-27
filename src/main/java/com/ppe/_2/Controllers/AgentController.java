package com.ppe._2.Controllers;

import com.ppe._2.Config.jwtService;
import com.ppe._2.Models.Agents;
import com.ppe._2.Services.AgentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/Agents")
public class AgentController {
    private final AgentService agentsService;
    private final jwtService jwtService;

    /* ➕ Créer un agent
    @PostMapping
    public ResponseEntity<Agents> creerAgent(@RequestBody Agents agent) {
        return ResponseEntity.ok(agentsService.creerAgent(agent));
    }*/

    @PostMapping
    public ResponseEntity<Agents> Creer(
            @RequestBody Agents agent,
            @RequestHeader("Authorization") String authHeader
    ) {
        String token = authHeader.substring(7);
        Long userId = jwtService.extractUserId(token);

        return ResponseEntity.ok(agentsService.creerAgent(userId, agent));
    }

    /*@PostMapping
    public ResponseEntity<Agents> creerAgent(
            @RequestParam String email,
            @RequestBody Agents agent
    ) {
        return ResponseEntity.ok(agentsService.creerAgent(email, agent));
    }*/

    // 🔄 Modifier un agent
    @PutMapping("/{id}")
    public ResponseEntity<Agents> modifierAgent(@PathVariable Long id, @RequestBody Agents agentMisAJour) {
        return agentsService.modifier(id, agentMisAJour)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 📋 Lister tous
    @GetMapping
    public ResponseEntity<List<Agents>> listerTous() {
        return ResponseEntity.ok(agentsService.listerTous());
    }

    // 🔍 Trouver par ID
    @GetMapping("/{id}")
    public ResponseEntity<Agents> trouverParId(@PathVariable Long id) {
        return agentsService.trouverParId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 🔍 Recherches spécifiques
    @GetMapping("/licence/{licence}")
    public ResponseEntity<Agents> trouverParLicence(@PathVariable String licence) {
        return agentsService.trouverParLicence(licence)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/nomAgence/{nomAgence}")
    public ResponseEntity<Agents> trouverParNomAgence(@PathVariable String nomAgence) {
        return agentsService.trouverParNomAgence(nomAgence)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/adresseAgence/{adresseAgence}")
    public ResponseEntity<Agents> trouverParAdresseAgence(@PathVariable String adresseAgence) {
        return agentsService.trouverParAdresseAgence(adresseAgence)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ❌ Supprimer un agent
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerAgent(@PathVariable Long id) {
        agentsService.supprimer(id);
        return ResponseEntity.noContent().build();
    }

    /*@GetMapping("/email/{email}")
    public ResponseEntity<Agents> getByEmail(@PathVariable String email) {
        return agentsService.trouverParEmail(email)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/by-email")
    public ResponseEntity<?> getAgentByEmail(@RequestParam String email) {
        return agentsService.trouverParEmail(email)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }*/
}
