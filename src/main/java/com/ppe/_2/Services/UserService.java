package com.ppe._2.Services;

import com.ppe._2.Models.Agents;
import com.ppe._2.Models.Status;
import com.ppe._2.Models.User;
import com.ppe._2.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.hibernate.Hibernate;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service @RequiredArgsConstructor
public class UserService {


    private final UserRepository repository ;
       /*
    public void saveUser(User user) {
        user.setStatus(Status.ONLINE);
        repository.save(user);

    }

    public void disconnectUser(User user) {
        var storedUser = repository.findById(user.getId())
                .orElse(null);
        if (storedUser != null) {
            storedUser.setStatus(Status.OFFLINE);
            repository.save(storedUser);
        }
    }*/

    public void saveUser(User user) {
        repository.findById(user.getId()).ifPresent(storedUser -> {
            storedUser.setStatus(Status.ONLINE);
            repository.save(storedUser);
            System.out.println("✅ ONLINE: " + storedUser.getEmail());
        });
    }

    public void disconnectUser(User user) {
        repository.findById(user.getId()).ifPresent(storedUser -> {
            storedUser.setStatus(Status.OFFLINE);
            repository.save(storedUser);
            System.out.println("✅ OFFLINE: " + storedUser.getEmail());
        });
    }


    public List<User> findConnectedUsers() {
        return repository.findAllByStatus(Status.ONLINE);
    }
    public Optional<User> trouverParEmail(String email) {
        return repository.findByEmail(email);
    }

    public List<User> listerTous() {
        return repository.findAll();
    }

    public void supprimer(Long id) {
        repository.deleteById(id);
    }

    public Optional<User> findById(Long id) {
        return repository.findById(id);
    }
}

