package com.ppe._2.Services;


import com.ppe._2.Models.ChatRoom;
import com.ppe._2.Repository.chatRoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ChatRoomService {
    private final chatRoomRepository chatRoomRepository;

    public Optional<String> getChatRoomId(
            String senderId,
            String recepientId,
            boolean createNewRoomIfNotExists
    ) {
        return chatRoomRepository.findBySenderIdAndRecipientId(senderId,recepientId)
                .map(ChatRoom::getChatId)
                .or(() ->{
                    if (createNewRoomIfNotExists) {
                        var chatId = createChatId(senderId, recepientId);
                        return Optional.of(chatId);

                    }
                    return Optional.empty();

                });

    }

    private String createChatId(String senderId, String recepientId) {
        var  chatId = String.format("%s_%s", senderId, recepientId);

        ChatRoom senderRecepient = ChatRoom.builder()
                .chatId(chatId)
                .senderId(senderId)
                .recipientId(recepientId)
                .build();

        ChatRoom Recepientsender = ChatRoom.builder()
                .chatId(chatId)
                .senderId(recepientId)
                .recipientId(senderId)
                .build();

        chatRoomRepository.save(senderRecepient);
        chatRoomRepository.save(Recepientsender);
        return chatId;
    }
}
