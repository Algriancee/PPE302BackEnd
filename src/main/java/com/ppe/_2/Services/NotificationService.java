package com.ppe._2.Services;

import com.ppe._2.Models.Validation;
import com.ppe._2.Repository.ValidationRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;



@AllArgsConstructor
@Service
public class NotificationService {

    private final JavaMailSender  javaMailSender;

    public void envoyer(Validation validation){
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("no-reply@RelaFoot");
        message.setTo(validation.getUser().getEmail());
        message.setSubject("votre Code d'activation ");

        String texte = String.format(
                " Bonjour %s,\\n\\nVotre code d'activation est : %s\\n\\nCe code expire dans 10 minutes.  ",
                validation.getUser().getNomUtilisateur(),
                validation.getCode()
        );

        message.setText(texte);

        javaMailSender.send(message);
    }



}

