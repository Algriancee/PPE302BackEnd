package com.ppe._2.Repository;

import com.ppe._2.Models.Agents;
import com.ppe._2.Models.Joueurs;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface AgentsRepository extends JpaRepository<Agents, Long> {
    Optional<Agents> findByLicence(String licence);
    Optional<Agents> findByNomAgence(String nomAgence);
    Optional<Agents> findByAdresseAgence(String adresseAgence);
    //@Query("SELECT a FROM Agents a WHERE a.email = :email")
    //Optional<Agents> findByEmail(@Param("email") String email);
}
