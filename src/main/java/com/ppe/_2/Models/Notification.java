package com.ppe._2.Models;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder @Getter
@Setter
@Table(name="notifications")
public class Notification {
    //@Id
    //@GeneratedValue(strategy = GenerationType.IDENTITY)
    //private Long id;

    //private String message;
    //private boolean lu;

    //@ManyToOne
    //private User user;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String message;

    private boolean lue = false;

    private LocalDateTime dateCreation;

    @ManyToOne
    private User destinataire;

    @ManyToOne
    private User expediteur;

    private String type; // EMAIL, MESSAGE, SYSTEM

}
