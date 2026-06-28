package com.chat.communitychat.controller;

import com.chat.communitychat.dto.ChatMessageDTO;
import com.chat.communitychat.model.ChatRoom;
import com.chat.communitychat.service.ChatMessageService;
import com.chat.communitychat.service.ChatRoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class RoomController {

    private final ChatRoomService roomService;
    private final ChatMessageService messageService;

    // ── Room endpoints ────────────────────────────────────────

    @GetMapping("/rooms")
    public List<ChatRoom> getAllRooms() {
        return roomService.getAllRooms();
    }

    @GetMapping("/rooms/{id}")
    public ResponseEntity<ChatRoom> getRoom(@PathVariable Long id) {
        return ResponseEntity.ok(roomService.getRoomById(id));
    }


    @PostMapping("/rooms")
    public ResponseEntity<ChatRoom> createRoom(@RequestBody Map<String, String> body) {
        ChatRoom room = roomService.createRoom(
                body.get("name"),
                body.get("description")
        );
        return ResponseEntity.ok(room);
    }

    @DeleteMapping("/rooms/{id}")
    public ResponseEntity<Void> deleteRoom(@PathVariable Long id) {
        roomService.deleteRoom(id);
        return ResponseEntity.noContent().build();
    }

    // ── Message history endpoints ─────────────────────────────

    @GetMapping("/messages/{roomId}")
    public List<ChatMessageDTO> getMessages(@PathVariable Long roomId) {
        return messageService.getRecentMessages(roomId);
    }

    @GetMapping("/messages/{roomId}/all")
    public List<ChatMessageDTO> getAllMessages(@PathVariable Long roomId) {
        return messageService.getAllMessages(roomId);
    }
}
