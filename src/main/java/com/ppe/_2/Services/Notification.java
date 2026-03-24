package com.ppe._2.Services;

import com.ppe._2.Models.User;
import com.ppe._2.Repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class Notification {
    /*@Autowired
    private NotificationRepository repo;

    public void notifyEmailContact(User agent, User joueur) {
        Notification n = new Notification();
        n.setExpediteur(agent);
        n.setDestinataire(joueur);
        n.setmessage("L’agent " + agent.getNomUtilisateur()
                + " vous a contacté par email. Vérifiez votre boîte mail.");
        n.setType("EMAIL");
        n.setDateCreation(LocalDateTime.now());

        repo.save(n);
    }*/
}
