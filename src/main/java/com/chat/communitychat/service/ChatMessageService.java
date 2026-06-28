package com.chat.communitychat.service;

import com.chat.communitychat.dto.ChatMessageDTO;
import com.chat.communitychat.model.ChatMessage;
import com.chat.communitychat.repository.ChatMessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ChatMessageService {

    private final ChatMessageRepository messageRepository;

    public ChatMessageDTO saveMessage(ChatMessageDTO dto) {
        ChatMessage entity = ChatMessage.builder()
                .sender(dto.getSender())
                .content(dto.getContent())
                .roomId(dto.getRoomId())
                .type(dto.getType() != null ? dto.getType() : ChatMessage.MessageType.CHAT)
                .build();

        ChatMessage saved = messageRepository.save(entity);
        return toDTO(saved);
    }

    public List<ChatMessageDTO> getRecentMessages(Long roomId) {
        return messageRepository
                .findTop50ByRoomIdOrderBySentAtDesc(roomId)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<ChatMessageDTO> getAllMessages(Long roomId) {
        return messageRepository
                .findByRoomIdOrderBySentAtAsc(roomId)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    private ChatMessageDTO toDTO(ChatMessage m) {
        return ChatMessageDTO.builder()
                .id(m.getId())
                .sender(m.getSender())
                .content(m.getContent())
                .roomId(m.getRoomId())
                .type(m.getType())
                .sentAt(m.getSentAt())
                .build();
    }
}
