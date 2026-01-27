package com.ppe._2.Repository;

import com.ppe._2.Models.Joueurs;
import com.ppe._2.Models.Medias;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MediasRepository extends JpaRepository<Medias, Long> {
    List<Medias> findByJoueurId(Long joueurId);
    List<Medias> findByType(String type);// VIDEO, CV
    //Optional<Medias> findByEmail(String email);
}
