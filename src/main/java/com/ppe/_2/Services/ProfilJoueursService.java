package com.ppe._2.Services;

import com.ppe._2.Models.Joueurs;
import com.ppe._2.Models.ProfilJoueurs;
import com.ppe._2.Repository.ProfilJoueursRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProfilJoueursService {

    private final ProfilJoueursRepository profilJoueurRepository;

    public ProfilJoueurs creerOuMettreAJour(ProfilJoueurs profil) {
        return profilJoueurRepository.save(profil);
    }

    public Optional<ProfilJoueurs> trouverParJoueur(Long joueurId) {
        return profilJoueurRepository.findByJoueurId(joueurId);
    }

    public Optional<ProfilJoueurs> modifier(Long id, ProfilJoueurs profilMisAJour) {
        return profilJoueurRepository.findById(id).map(profil -> {
            profil.setBiographie(profilMisAJour.getBiographie());
            profil.setParcours(profilMisAJour.getParcours());
            profil.setPalmares(profilMisAJour.getPalmares());
            profil.setJoueur(profilMisAJour.getJoueur());
            return profilJoueurRepository.save(profil);
        });
    }

    public Optional<ProfilJoueurs> trouverParId(Long id) {
        return profilJoueurRepository.findById(id);
    }

    public Optional<ProfilJoueurs> trouverParJoueurId(Long joueurId) {
        return profilJoueurRepository.findByJoueurId(joueurId);
    }

    public List<ProfilJoueurs> listerTous() {
        return profilJoueurRepository.findAll();
    }


    public void supprimer(Long id) {
        profilJoueurRepository.deleteById(id);
    }

    //public Optional<ProfilJoueurs> trouverParEmail(String email) {
        //return profilJoueurRepository.findByEmail(email);
    //}


}
