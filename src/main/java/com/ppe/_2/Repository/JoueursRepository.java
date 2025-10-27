package com.ppe._2.Repository;

import com.ppe._2.Models.Joueurs;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface JoueursRepository extends JpaRepository<Joueurs, Long> {
    List<Joueurs> findByNationalite(String nationalite);
    List<Joueurs> findByTaille(Double taille);
    List<Joueurs> findByPiedFort(String piedFort);
    List<Joueurs> findByPoste(String poste);
    List<Joueurs> findByDateNaissance(LocalDate dateNaissance);

}
