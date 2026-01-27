package com.ppe._2.Repository;

import com.ppe._2.Models.Joueurs;
import com.ppe._2.Models.ProfilJoueurs;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProfilJoueursRepository extends JpaRepository<ProfilJoueurs, Long> {

    Optional<ProfilJoueurs> findByJoueurId(Long joueurId);
    //Optional<ProfilJoueurs> findByEmail(String email);

}
