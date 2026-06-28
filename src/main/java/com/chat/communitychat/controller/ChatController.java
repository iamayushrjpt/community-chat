package com.chat.communitychat.controller;

import com.chat.communitychat.dto.ChatMessageDTO;
import com.chat.communitychat.model.ChatMessage.MessageType;
import com.chat.communitychat.service.ChatMessageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.*;
import org.springframework.messaging.simp.SimpMessageSendingOperations;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
@Slf4j
public class ChatController {

    private final ChatMessageService messageService;
    private final SimpMessageSendingOperations messagingTemplate;


    @MessageMapping("/chat.send/{roomId}")
    @SendTo("/topic/room/{roomId}")
    public ChatMessageDTO sendMessage(
            @DestinationVariable Long roomId,
            @Payload ChatMessageDTO messageDTO) {

        messageDTO.setRoomId(roomId);
        messageDTO.setType(MessageType.CHAT);

        ChatMessageDTO saved = messageService.saveMessage(messageDTO);
        log.debug("Message saved and broadcasting to room {}: {}", roomId, saved.getContent());
        return saved;
    }


    @MessageMapping("/chat.join/{roomId}")
    @SendTo("/topic/room/{roomId}")
    public ChatMessageDTO joinRoom(
            @DestinationVariable Long roomId,
            @Payload ChatMessageDTO messageDTO) {

        messageDTO.setRoomId(roomId);
        messageDTO.setType(MessageType.JOIN);
        messageDTO.setContent(messageDTO.getSender() + " joined the room");

        ChatMessageDTO saved = messageService.saveMessage(messageDTO);
        log.info("User {} joined room {}", messageDTO.getSender(), roomId);
        return saved;
    }

    @MessageMapping("/chat.leave/{roomId}")
    @SendTo("/topic/room/{roomId}")
    public ChatMessageDTO leaveRoom(
            @DestinationVariable Long roomId,
            @Payload ChatMessageDTO messageDTO) {

        messageDTO.setRoomId(roomId);
        messageDTO.setType(MessageType.LEAVE);
        messageDTO.setContent(messageDTO.getSender() + " left the room");

        ChatMessageDTO saved = messageService.saveMessage(messageDTO);
        log.info("User {} left room {}", messageDTO.getSender(), roomId);
        return saved;
    }
}
