package com.ppe._2.Repository;

import com.ppe._2.Models.Joueurs;
import com.ppe._2.Models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface JoueursRepository extends JpaRepository<Joueurs, Long> {
    List<Joueurs> findByNationalite(String nationalite);
    List<Joueurs> findByTaille(Double taille);
    List<Joueurs> findByPiedFort(String piedFort);
    List<Joueurs> findByPoste(String poste);
    List<Joueurs> findByDateNaissance(LocalDate dateNaissance);
    //@Query("SELECT j FROM Joueurs j WHERE j.email = :email")
    //Optional<Joueurs> findByEmail(@Param("email") String email);
    //Optional<Joueurs> findByEmail(String email);

    Optional<Joueurs> findBynom(String nom);

    Optional<Joueurs> findByUserId(Long userId);



}
