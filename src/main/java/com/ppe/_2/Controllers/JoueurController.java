package com.ppe._2.Controllers;


import com.ppe._2.Config.jwtService;
import com.ppe._2.Models.Joueurs;
import com.ppe._2.Services.JoueursService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/joueurs")
public class JoueurController {
    private final JoueursService joueursService;
    private final jwtService jwtService;



    // ➕ Créer un joueur
    /*@PostMapping
    public ResponseEntity<Joueurs> creerJoueur(@RequestBody Joueurs joueur) {
        return ResponseEntity.ok(joueursService.creerJoueur(joueur));
    }*/

    @PostMapping
    public ResponseEntity<Joueurs> creer(
            @RequestBody Joueurs joueur,
            @RequestHeader("Authorization") String authHeader
    ) {
        String token = authHeader.substring(7);
        Long userId = jwtService.extractUserId(token);

        return ResponseEntity.ok(joueursService.creerJoueur(userId, joueur));
    }




    // 🔄 Modifier un joueur
    @PutMapping("/{id}")
    public ResponseEntity<Joueurs> modifierJoueur(@PathVariable Long id, @RequestBody Joueurs joueurMisAJour) {
        return joueursService.modifier(id, joueurMisAJour)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 📋 Lister tous les joueurs
    @GetMapping
    public ResponseEntity<List<Joueurs>> listerTous() {
        return ResponseEntity.ok(joueursService.listerTous());
    }

    // 🔍 Trouver par ID
    /*@GetMapping("/{id}")
    public ResponseEntity<Joueurs> trouverParId(@PathVariable Long id) {
        return joueursService.trouverParId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }*/

    @GetMapping("/{id}")
    public ResponseEntity<Joueurs> getById(@PathVariable Long id) {
        return joueursService.trouverParId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 🔍 Recherches
    @GetMapping("/nationalite/{nationalite}")
    public ResponseEntity<List<Joueurs>> rechercherParNationalite(@PathVariable String nationalite) {
        return ResponseEntity.ok(joueursService.rechercherParNationalite(nationalite));
    }

    @GetMapping("/poste/{poste}")
    public ResponseEntity<List<Joueurs>> rechercherParPoste(@PathVariable String poste) {
        return ResponseEntity.ok(joueursService.rechercherParPoste(poste));
    }

    @GetMapping("/taille/{taille}")
    public ResponseEntity<List<Joueurs>> rechercherParTaille(@PathVariable double taille) {
        return ResponseEntity.ok(joueursService.rechercherParTaille(taille));
    }

    @GetMapping("/piedFort/{piedFort}")
    public ResponseEntity<List<Joueurs>> rechercherParPiedFort(@PathVariable String piedFort) {
        return ResponseEntity.ok(joueursService.rechercherParPiedFort(piedFort));
    }

    @GetMapping("/dateNaissance/{dateNaissance}")
    public ResponseEntity<List<Joueurs>> rechercherParDateNaissance(@PathVariable String dateNaissance) {
        LocalDate date = LocalDate.parse(dateNaissance);
        return ResponseEntity.ok(joueursService.rechercherParDateNaissance(date));
    }

    // ❌ Supprimer un joueur
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerJoueur(@PathVariable Long id) {
        joueursService.supprimer(id);
        return ResponseEntity.noContent().build();
    }

    /*@GetMapping("/email/{email}")
    public ResponseEntity<Joueurs> getByEmail(@PathVariable String email) {
        return joueursService.trouverParEmail(email)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }*/
    // ✅ EMAIL AVEC REQUEST PARAM (SÛR)
    /*@GetMapping("/by-email")
    public ResponseEntity<Joueurs> getByEmail(@RequestParam String email) {

        return joueursService.trouverParEmail(email)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/by-email")
    public ResponseEntity<Joueurs> getByEmail(@RequestParam String email) {

        return joueursService.trouverParEmail(email)
                .map(joueur -> ResponseEntity.ok(joueur))
                .orElse(ResponseEntity.notFound().build());
    }*/

}
