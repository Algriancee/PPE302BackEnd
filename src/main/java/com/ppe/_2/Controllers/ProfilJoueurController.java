package com.ppe._2.Controllers;


import com.ppe._2.Models.Joueurs;
import com.ppe._2.Models.ProfilJoueurs;
import com.ppe._2.Services.ProfilJoueursService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/ProfilJoueurs")
public class ProfilJoueurController {

    private final ProfilJoueursService profilJoueursService;

    // ➕ Créer un profil
    @PostMapping
    public ResponseEntity<ProfilJoueurs> creerProfil(@RequestBody ProfilJoueurs profil) {
        return ResponseEntity.ok(profilJoueursService.creerOuMettreAJour(profil));
    }

    // 🔄 Modifier un profil
    @PutMapping("/{id}")
    public ResponseEntity<ProfilJoueurs> modifierProfil(@PathVariable Long id, @RequestBody ProfilJoueurs profilMisAJour) {
        return profilJoueursService.modifier(id, profilMisAJour)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 📋 Lister tous les profils
    @GetMapping
    public ResponseEntity<List<ProfilJoueurs>> listerTous() {
        return ResponseEntity.ok(profilJoueursService.listerTous());
    }

    // 🔍 Trouver un profil par ID
    @GetMapping("/{id}")
    public ResponseEntity<ProfilJoueurs> trouverParId(@PathVariable Long id) {
        return profilJoueursService.trouverParId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 🔍 Trouver un profil par joueurId
    @GetMapping("/joueur/{joueurId}")
    public ResponseEntity<ProfilJoueurs> trouverParJoueur(@PathVariable Long joueurId) {
        return profilJoueursService.trouverParJoueurId(joueurId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ❌ Supprimer un profil
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerProfil(@PathVariable Long id) {
        profilJoueursService.supprimer(id);
        return ResponseEntity.noContent().build();
    }

    /*@GetMapping("/email/{email}")
    public ResponseEntity<ProfilJoueurs> getByEmail(@PathVariable String email) {
        Optional<ProfilJoueurs> profilJoueurs = profilJoueursService.trouverParEmail(email);

        return profilJoueurs.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }*/
}
