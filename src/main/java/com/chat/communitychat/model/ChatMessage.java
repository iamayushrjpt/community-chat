package com.chat.communitychat.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "chat_messages")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChatMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String sender;          // username of the person who sent it

    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;         // the actual message text

    @Column(name = "room_id", nullable = false)
    private Long roomId;            // which room this message belongs to

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id", insertable = false, updatable = false)
    @JsonBackReference
    private ChatRoom room;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private MessageType type = MessageType.CHAT;

    @Column(name = "sent_at")
    private LocalDateTime sentAt;

    @PrePersist
    protected void onCreate() {
        this.sentAt = LocalDateTime.now();
    }

    /**
     * CHAT     = normal message
     * JOIN     = "Alice joined the room" system message
     * LEAVE    = "Alice left the room" system message
     */
    public enum MessageType {
        CHAT, JOIN, LEAVE
    }
}
