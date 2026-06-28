# Community Chat — Spring Boot WebSocket

A real-time group chat system built with Spring Boot, STOMP WebSocket, and MySQL.

## Tech stack

| Layer      | Technology                        |
|------------|-----------------------------------|
| Backend    | Spring Boot 3.2, Java 17          |
| Messaging  | Spring WebSocket + STOMP          |
| Database   | MySQL + Spring Data JPA           |
| Security   | Spring Security (basic auth)      |
| Frontend   | Plain HTML + SockJS + STOMP.js    |

## Project structure

```
src/main/java/com/chat/communitychat/
├── CommunityChatApplication.java   ← entry point
├── config/
│   ├── WebSocketConfig.java        ← registers /ws endpoint + broker
│   └── SecurityConfig.java         ← permits WebSocket + API routes
├── model/
│   ├── ChatRoom.java               ← rooms table
│   └── ChatMessage.java            ← messages table
├── repository/
│   ├── ChatRoomRepository.java
│   └── ChatMessageRepository.java
├── service/
│   ├── ChatRoomService.java
│   └── ChatMessageService.java
├── controller/
│   ├── ChatController.java         ← handles WebSocket messages (@MessageMapping)
│   └── RoomController.java         ← handles REST API (@GetMapping etc.)
└── dto/
    └── ChatMessageDTO.java         ← JSON shape sent over WebSocket

src/main/resources/
├── application.properties          ← DB config, JPA settings
└── static/
    └── index.html                  ← full chat UI (HTML + JS)
```

## Setup steps

### 1. Create the MySQL database
```sql
CREATE DATABASE chatdb;
```

### 2. Update application.properties
Edit `src/main/resources/application.properties` and set your DB password:
```
spring.datasource.password=YOUR_PASSWORD
```

### 3. Run the app
```bash
mvn spring-boot:run
```
Spring will auto-create the `chat_rooms` and `chat_messages` tables on first run.

### 4. Create a room (use any REST client or curl)
```bash
curl -X POST http://localhost:8080/api/rooms \
  -H "Content-Type: application/json" \
  -d '{"name":"general","description":"General discussion"}'
```

### 5. Open the chat UI
Go to `http://localhost:8080` in your browser.
Open the same URL in a second tab, enter different usernames, and chat!

## WebSocket flow

```
Client (Tab A)
  → sends to:    /app/chat.send/{roomId}
  → controller:  ChatController.sendMessage()
  → saved to DB
  → broker sends to:  /topic/room/{roomId}
  → all subscribers (Tab A, Tab B, Tab C...) receive the message
```

## REST API endpoints

| Method | URL                          | Description               |
|--------|------------------------------|---------------------------|
| GET    | /api/rooms                   | List all rooms            |
| POST   | /api/rooms                   | Create a room             |
| GET    | /api/rooms/{id}              | Get one room              |
| DELETE | /api/rooms/{id}              | Delete a room             |
| GET    | /api/messages/{roomId}       | Last 50 messages          |
| GET    | /api/messages/{roomId}/all   | Full message history      |

## Test credentials (dev only)
- alice / password
- bob / password
