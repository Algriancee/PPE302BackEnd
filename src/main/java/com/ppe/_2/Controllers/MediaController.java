package com.ppe._2.Controllers;


import com.ppe._2.Models.Medias;
import com.ppe._2.Models.ProfilJoueurs;
import com.ppe._2.Services.MediasService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/medias")
public class MediaController {

    private final MediasService mediasService;

    // ➕ Ajouter un média
    @PostMapping
    public ResponseEntity<Medias> ajouterMedia(@RequestBody Medias media) {
        return ResponseEntity.ok(mediasService.ajouterMedia(media));
    }

    // 🔄 Modifier un média
    @PutMapping("/{id}")
    public ResponseEntity<Medias> modifierMedia(@PathVariable Long id, @RequestBody Medias mediaMisAJour) {
        return mediasService.modifier(id, mediaMisAJour)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 📋 Lister tous les médias
    @GetMapping
    public ResponseEntity<List<Medias>> listerTous() {
        return ResponseEntity.ok(mediasService.listerTous());
    }

    // 🔍 Trouver par ID
    @GetMapping("/{id}")
    public ResponseEntity<Medias> trouverParId(@PathVariable Long id) {
        return mediasService.trouverParId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 🔍 Trouver par joueur
    @GetMapping("/joueur/{joueurId}")
    public ResponseEntity<List<Medias>> trouverParJoueur(@PathVariable Long joueurId) {
        return ResponseEntity.ok(mediasService.trouverParJoueur(joueurId));
    }

    // 🔍 Trouver par type
    @GetMapping("/type/{type}")
    public ResponseEntity<List<Medias>> trouverParType(@PathVariable String type) {
        return ResponseEntity.ok(mediasService.trouverParType(type));
    }

    // ❌ Supprimer un média
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerMedia(@PathVariable Long id) {
        mediasService.supprimer(id);
        return ResponseEntity.noContent().build();
    }

    /*@GetMapping("/email/{email}")
    public ResponseEntity<Medias> getByEmail(@PathVariable String email) {
        Optional<Medias> medias = mediasService.trouverParEmail(email);

        return medias.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }*/
}
