package com.ppe._2.Services;

import com.ppe._2.Models.Agents;
import com.ppe._2.Repository.AgentsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AgentService {
    private final AgentsRepository agentRepository;

    public Agents creerAgent(Agents agent) {
        return agentRepository.save(agent);
    }

    public Optional<Agents> modifier(Long id, Agents agentMisAJour) {
        return agentRepository.findById(id).map(agent -> {
            agent.setNomAgence(agentMisAJour.getNomAgence());
            agent.setLicence(agentMisAJour.getLicence());
            agent.setAdresseAgence(agentMisAJour.getAdresseAgence());
            agent.setPaysAgence(agentMisAJour.getPaysAgence());
            return agentRepository.save(agent);
        });
    }

    public Optional<Agents> trouverParLicence(String licence) {
        return agentRepository.findByLicence( licence);
    }
    public Optional<Agents> trouverParNomAgence(String nomAgence) {
        return agentRepository.findByNomAgence(nomAgence);
    }
    public Optional<Agents> trouverParAdresseAgence(String adresseAgence) {
        return agentRepository.findByAdresseAgence(adresseAgence);
    }

    public List<Agents> listerTous() {
        return agentRepository.findAll();
    }

    public Optional<Agents> trouverParId(Long id) {
        return agentRepository.findById(id);
    }

    public void supprimer(Long id) {
        agentRepository.deleteById(id);
    }

}
