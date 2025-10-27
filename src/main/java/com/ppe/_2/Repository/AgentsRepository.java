package com.ppe._2.Repository;

import com.ppe._2.Models.Agents;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AgentsRepository extends JpaRepository<Agents, Long> {
    Optional<Agents> findByLicence(String licence);
    Optional<Agents> findByNomAgence(String nomAgence);
    Optional<Agents> findByAdresseAgence(String adresseAgence);

}
