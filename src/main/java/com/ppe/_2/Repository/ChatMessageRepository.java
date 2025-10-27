package com.ppe._2.Repository;

import com.ppe._2.Models.ChatMessage;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface ChatMessageRepository extends CrudRepository<ChatMessage, String> {

    List<ChatMessage> findByChatId(String s);
}
