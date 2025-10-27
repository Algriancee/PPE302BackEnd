package com.ppe._2.Repository;

import com.ppe._2.Models.Agents;
import com.ppe._2.Models.ChatRoom;
import com.ppe._2.Models.Joueurs;
import org.aspectj.weaver.loadtime.Agent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface chatRoomRepository extends JpaRepository<ChatRoom, String> {

    Optional<ChatRoom> findBySenderIdAndRecipientId(String senderId, String recepientId) ;


    //Optional<ChatRoom> findByJoueurAndAgent(String senderId, String recipientId);

}
