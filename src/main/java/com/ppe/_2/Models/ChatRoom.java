package com.ppe._2.Models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
@Table(name="chatrooms")
public class ChatRoom {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long  id;
    private String chatId;
    private String senderId;
    private String recipientId;


    // Un joueur
    //@ManyToOne
    //@JoinColumn(name = "joueur_id")
    //private Joueurs joueur;

    // Un agent
    //@ManyToOne
    //@JoinColumn(name = "agent_id")
    //private Agents agent;


}
