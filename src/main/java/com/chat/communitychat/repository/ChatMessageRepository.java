package com.chat.communitychat.repository;

import com.chat.communitychat.model.ChatMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {

    List<ChatMessage> findByRoomIdOrderBySentAtAsc(Long roomId);


    List<ChatMessage> findTop50ByRoomIdOrderBySentAtDesc(Long roomId);

    // count messages in a room
    long countByRoomId(Long roomId);
}
