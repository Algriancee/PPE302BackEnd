package com.ppe._2.Services;

import com.ppe._2.Models.Agents;
import com.ppe._2.Models.User;
import com.ppe._2.Repository.AgentsRepository;
import com.ppe._2.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AgentService {
    private final AgentsRepository agentRepository;
    private final UserRepository userRepository;

    /*public Agents creerAgent(Agents agentData) {


        Agents agent = new Agents();



        agent.setNomAgence(agentData.getNomAgence());
        agent.setLicence(agentData.getLicence());
        agent.setAdresseAgence(agentData.getAdresseAgence());
        agent.setPaysAgence(agentData.getPaysAgence());

        return agentRepository.save(agent);
    }*/

    public Agents creerAgent(Long userId, Agents data) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User introuvable"));

        // Si le joueur existe déjà → mise à jour
        if (agentRepository.existsById(userId)) {
            throw new RuntimeException("Agent déjà existant");
        }

        Agents agent = Agents.builder()
                .user(user)
                .nom(data.getNom())
                .prenoms(data.getPrenoms())
                .nomAgence(data.getNomAgence())
                .licence(data.getLicence())
                .adresseAgence(data.getAdresseAgence())
                .paysAgence(data.getPaysAgence())

                .build();

        return agentRepository.save(agent);
    }

    /*public Agents creerAgent(String email, Agents agentData) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User introuvable"));

        Agents agent = new Agents();
        agent.setId(user.getId()); // 🔥 MÊME ID
        //agent.setUser(user);
        agent.setEmail(user.getEmail());
        agent.setPassword(user.getPassword());
        agent.setRole(user.getRole());


        agent.setNomAgence(agentData.getNomAgence());
        agent.setLicence(agentData.getLicence());
        agent.setAdresseAgence(agentData.getAdresseAgence());
        agent.setPaysAgence(agentData.getPaysAgence());

        return agentRepository.save(agent);
    }*/



    public Optional<Agents> modifier(Long id, Agents agentMisAJour) {
        return agentRepository.findById(id).map(agent -> {

            agent.setNom(agentMisAJour.getNom());
            agent.setPrenoms(agentMisAJour.getPrenoms());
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

    //public Optional<Agents> trouverParEmail(String email) {
        //return agentRepository.findByEmail(email);
    //}

}
