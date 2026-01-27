package com.ppe._2.Services;


import com.ppe._2.Models.Medias;
import com.ppe._2.Models.ProfilJoueurs;
import com.ppe._2.Repository.MediasRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MediasService {
    private final MediasRepository mediaRepository;

    public Medias ajouterMedia(Medias media) {
        return mediaRepository.save(media);
    }

    public Optional<Medias> modifier(Long id, Medias mediaMisAJour) {
        return mediaRepository.findById(id).map(media -> {
            media.setType(mediaMisAJour.getType());
            media.setUrl(mediaMisAJour.getUrl());
            media.setDescription(mediaMisAJour.getDescription());
            media.setDateUpload(mediaMisAJour.getDateUpload());
            //media.setJoueur(mediaMisAJour.getJoueur());
            return mediaRepository.save(media);
        });
    }
    public List<Medias> listerTous() {
        return mediaRepository.findAll();
    }

    public List<Medias> trouverParJoueur(Long joueurId) {
        return mediaRepository.findByJoueurId(joueurId);
    }

    public List<Medias> trouverParType(String type) {
        return mediaRepository.findByType(type);
    }

    public Optional<Medias> trouverParId(Long id) {
        return mediaRepository.findById(id);
    }

    public void supprimer(Long id) {
        mediaRepository.deleteById(id);
    }

    //public Optional<Medias> trouverParEmail(String email) {
        //return mediaRepository.findByEmail(email);
    //}
}
