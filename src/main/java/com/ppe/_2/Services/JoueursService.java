package com.ppe._2.Services;


import com.ppe._2.Models.Joueurs;
import com.ppe._2.Models.User;
import com.ppe._2.Repository.JoueursRepository;
import com.ppe._2.Repository.UserRepository;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class JoueursService {
    private final JoueursRepository joueurRepository;
    private final UserRepository userRepository;

    //public Joueurs creerJoueur(Joueurs joueur) {
        //return joueurRepository.save(joueur);
    //}
    /*public Joueurs creerJoueur(Joueurs joueur) {
        // Vérifier si un User existe déjà avec cet email
        Optional<User> existingUser = userRepository.findByEmail(joueur.getEmail());
        if (existingUser.isPresent()) {
            // Assigner l'ID du User existant au Joueurs pour éviter un doublon
            joueur.setId(existingUser.get().getId());
        }
        // Si pas d'existingUser, créer un nouveau Joueurs (avec un nouvel ID, pour les cas où le User n'existe pas)

        if (joueur.getProfil() != null) {
            joueur.getProfil().setJoueur(joueur);
        }

        return joueurRepository.save(joueur);
    }
    @Autowired
    private EntityManager entityManager;

    @Transactional
    public Joueurs creerJoueur(Joueurs joueur) {
        Optional<User> existingUser = userRepository.findByEmail(joueur.getEmail());
        if (existingUser.isPresent()) {
            Joueurs newJoueur = Joueurs.builder()
                    .id(existingUser.get().getId())
                    .nom(joueur.getNom())
                    .prenoms(joueur.getPrenoms())
                    .email(joueur.getEmail())
                    .telephone(joueur.getTelephone())
                    .role(joueur.getRole())
                    .dateNaissance(joueur.getDateNaissance())
                    .poste(joueur.getPoste())
                    .taille(joueur.getTaille())
                    .poids(joueur.getPoids())
                    .nationalite(joueur.getNationalite())
                    .adresse(joueur.getAdresse())
                    .piedFort(joueur.getPiedFort())
                    .niveau(joueur.getNiveau())
                    .profil(joueur.getProfil())
                    .medias(joueur.getMedias())
                    .build();

            if (newJoueur.getProfil() != null) {
                newJoueur.getProfil().setJoueur(newJoueur);
            }

            Joueurs mergedJoueur = entityManager.merge(newJoueur);
            return mergedJoueur;
        } else {
            if (joueur.getProfil() != null) {
                joueur.getProfil().setJoueur(joueur);
            }
            return joueurRepository.save(joueur);
        }
    }*/

    /** ➕ Créer ou compléter le joueur connecté */
    public Joueurs creerJoueur(Long userId, Joueurs data) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User introuvable"));

        // Si le joueur existe déjà → mise à jour
        if (joueurRepository.existsById(userId)) {
            throw new RuntimeException("Joueur déjà existant");
        }

        Joueurs joueur = Joueurs.builder()
                .user(user)
                .nom(data.getNom())
                .prenoms(data.getPrenoms())
                .dateNaissance(data.getDateNaissance())
                .poste(data.getPoste())
                .taille(data.getTaille())
                .poids(data.getPoids())
                .nationalite(data.getNationalite())
                .adresse(data.getAdresse())
                .piedFort(data.getPiedFort())
                .niveau(data.getNiveau())
                .build();

        return joueurRepository.save(joueur);
    }


    public List<Joueurs> rechercherParNationalite(String nationalite) {
        return joueurRepository.findByNationalite(nationalite);
    }

    public List<Joueurs> rechercherParPoste(String poste) {
        return joueurRepository.findByPoste(poste);
    }
    public List<Joueurs> rechercherParTaille(Double taille) {
        return joueurRepository.findByTaille(taille);
    }

    public List<Joueurs> rechercherParPiedFort(String piedFort) {
        return joueurRepository.findByPiedFort(piedFort);
    }
    public List<Joueurs> rechercherParDateNaissance(LocalDate  dateNaissance) {
        return joueurRepository.findByDateNaissance(dateNaissance);
    }

    public Optional<Joueurs> modifier(Long id, Joueurs joueurMisAJour) {
        return joueurRepository.findById(id).map(joueur -> {
            joueur.setNom(joueurMisAJour.getNom());
            joueur.setPrenoms(joueurMisAJour.getPrenoms());


            joueur.setDateNaissance(joueurMisAJour.getDateNaissance());
            joueur.setPoste(joueurMisAJour.getPoste());
            joueur.setTaille(joueurMisAJour.getTaille());
            joueur.setPoids(joueurMisAJour.getPoids());
            joueur.setNationalite(joueurMisAJour.getNationalite());
            joueur.setAdresse(joueurMisAJour.getAdresse());
            joueur.setPiedFort(joueurMisAJour.getPiedFort());
            joueur.setNiveau(joueurMisAJour.getNiveau());

            return joueurRepository.save(joueur);
        });
    }

    /** 🔄 Modifier
    public Optional<Joueurs> modifier(Long id, Joueurs data) {
        return joueurRepository.findById(id).map(j -> {
            j.setNom(data.getNom());
            j.setPrenoms(data.getPrenoms());
            j.setPoste(data.getPoste());
            j.setNationalite(data.getNationalite());
            return j;
        });

    }    */

    public List<Joueurs> listerTous() {
        return joueurRepository.findAll();
    }

    /** 🔍 Trouver joueur par ID USER */
    public Optional<Joueurs> trouverParId(Long userId) {
        return joueurRepository.findById(userId);
    }

    public void supprimer(Long id) {
        joueurRepository.deleteById(id);
    }

    //public Optional<Joueurs> trouverParEmail(String email) {
        //return joueurRepository.findByEmail(email);
    //}
}
