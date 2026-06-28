package com.chat.communitychat;

import com.chat.communitychat.dto.ChatMessageDTO;
import com.chat.communitychat.model.ChatMessage.MessageType;
import com.chat.communitychat.service.ChatMessageService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@SpringBootTest
class CommunityChatApplicationTests {

    @Autowired
    private ChatMessageService messageService;

    @MockBean
    private com.chat.communitychat.repository.ChatMessageRepository messageRepository;

    @Test
    void contextLoads() {
        // verifies the Spring application context starts without errors
    }

    @Test
    void saveMessage_shouldReturnDTOWithCorrectFields() {
        // arrange
        ChatMessageDTO input = ChatMessageDTO.builder()
                .sender("alice")
                .content("Hello everyone!")
                .roomId(1L)
                .type(MessageType.CHAT)
                .build();

        com.chat.communitychat.model.ChatMessage savedEntity =
                com.chat.communitychat.model.ChatMessage.builder()
                        .id(1L)
                        .sender("alice")
                        .content("Hello everyone!")
                        .roomId(1L)
                        .type(MessageType.CHAT)
                        .sentAt(java.time.LocalDateTime.now())
                        .build();

        when(messageRepository.save(any())).thenReturn(savedEntity);

        // act
        ChatMessageDTO result = messageService.saveMessage(input);

        // assert
        assertThat(result.getSender()).isEqualTo("alice");
        assertThat(result.getContent()).isEqualTo("Hello everyone!");
        assertThat(result.getRoomId()).isEqualTo(1L);
        assertThat(result.getType()).isEqualTo(MessageType.CHAT);
        assertThat(result.getId()).isEqualTo(1L);
    }
}
