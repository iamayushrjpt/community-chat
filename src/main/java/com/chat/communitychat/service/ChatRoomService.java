package com.chat.communitychat.service;

import com.chat.communitychat.model.ChatRoom;
import com.chat.communitychat.repository.ChatRoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ChatRoomService {

    private final ChatRoomRepository roomRepository;

    public List<ChatRoom> getAllRooms() {
        return roomRepository.findAll();
    }

    public ChatRoom getRoomById(Long id) {
        return roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found: " + id));
    }

    public ChatRoom createRoom(String name, String description) {
        if (roomRepository.existsByName(name)) {
            throw new RuntimeException("Room already exists: " + name);
        }
        ChatRoom room = ChatRoom.builder()
                .name(name)
                .description(description)
                .build();
        return roomRepository.save(room);
    }

    public void deleteRoom(Long id) {
        roomRepository.deleteById(id);
    }
}
