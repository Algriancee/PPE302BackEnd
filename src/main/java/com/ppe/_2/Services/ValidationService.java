package com.ppe._2.Services;


import com.ppe._2.Models.User;
import com.ppe._2.Models.Validation;
import com.ppe._2.Repository.UserRepository;
import com.ppe._2.Repository.ValidationRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Map;
import java.util.Random;

import static java.time.temporal.ChronoUnit.MINUTES;



@Service
@RequiredArgsConstructor
public class ValidationService {

    private final ValidationRepository validationRepository;
    private final NotificationService notificationService;
    private final UserRepository userRepository;

    /*public void enregistrer(User user){

        Validation validation = new Validation();
        validation.setUser(user);
        Instant creation = Instant.now();
        validation.setCreation(creation);
        Instant expiration = creation.plus(10,MINUTES);
        validation.setExpiration(expiration);
        Random random = new Random();
        int randomInteger = random.nextInt(9999);
        String code = String.format("%06d", randomInteger);

        Validation.setCode(code);
        this.validationRepository.save(validation);
        this.notificationService.envoyer(validation);


    }

    private final ValidationRepository validationRepository;
    private final NotificationService notificationService;*/

    public void enregistrer(User user) {

        Instant creation = Instant.now();
        Instant expiration = creation.plus(10, ChronoUnit.MINUTES);

        String code = String.format("%06d", new Random().nextInt(999999));

        Validation validation = Validation.builder()
                .user(user)
                .creation(creation)
                .expiration(expiration)
                .code(code)
                .build();

        validationRepository.save(validation);

        notificationService.envoyer(validation);
    }
    public void validerCode(Map<String, String> activation) {
        // 1. Trouver la validation par le code
        Validation validation = validationRepository
                .findByCode(activation.get("code"))
                .orElseThrow(() -> new RuntimeException("Code invalide"));

        // 2. Vérifier l'expiration
        if (Instant.now().isAfter(validation.getExpiration())) {
            throw new RuntimeException("Code expiré, veuillez vous réinscrire");
        }

        // 3. Activer l'utilisateur
        User user = validation.getUser();
        user.setEnabled(true);
        userRepository.save(user);

        // 4. Marquer la date d'activation
        validation.setActivation(Instant.now());
        validationRepository.save(validation);
    }
}
