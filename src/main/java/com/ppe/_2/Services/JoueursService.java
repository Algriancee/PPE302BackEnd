package com.ppe._2.Services;


import com.ppe._2.Models.Joueurs;
import com.ppe._2.Repository.JoueursRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class JoueursService {
    private final JoueursRepository joueurRepository;

    public Joueurs creerJoueur(Joueurs joueur) {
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
            joueur.setDateNaissance(joueurMisAJour.getDateNaissance());
            joueur.setPoste(joueurMisAJour.getPoste());
            joueur.setTaille(joueurMisAJour.getTaille());
            joueur.setPoids(joueurMisAJour.getPoids());
            joueur.setNationalite(joueurMisAJour.getNationalite());
            joueur.setAdresse(joueurMisAJour.getAdresse());
            joueur.setPiedFort(joueurMisAJour.getPiedFort());
            joueur.setNiveau(joueurMisAJour.getNiveau());
            joueur.setProfil(joueurMisAJour.getProfil());
            joueur.setMedias(joueurMisAJour.getMedias());
            return joueurRepository.save(joueur);
        });
    }

    public List<Joueurs> listerTous() {
        return joueurRepository.findAll();
    }

    public Optional<Joueurs> trouverParId(Long id) {
        return joueurRepository.findById(id);
    }

    public void supprimer(Long id) {
        joueurRepository.deleteById(id);
    }
}
