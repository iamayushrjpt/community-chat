package com.chat.communitychat.dto;

import com.chat.communitychat.model.ChatMessage.MessageType;
import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChatMessageDTO {

    private Long id;

    private String sender;      // username

    private String content;     // message text

    private Long roomId;        // which room

    private MessageType type;   // CHAT / JOIN / LEAVE

    private LocalDateTime sentAt;
}
