package com.spantag.chatWebsocket.controller;

import com.spantag.chatWebsocket.dto.ChatMessageDTO;
import com.spantag.chatWebsocket.model.MessageType;
import com.spantag.chatWebsocket.service.ChatService;
import java.time.Instant;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    /** User joins a room — broadcast JOIN event, no DB write */
    @MessageMapping("/chat/{room}/join")
    @SendTo("/topic/chat/{room}")
    public ChatMessageDTO join(
            @DestinationVariable String room,
            @Payload ChatMessageDTO msg,
            SimpMessageHeaderAccessor accessor) {

        var attrs = accessor.getSessionAttributes();
        if (attrs != null) {
            attrs.put("username",    msg.getSender());
            attrs.put("room",        room);
            attrs.put("avatarColor", msg.getAvatarColor());
        }

        return ChatMessageDTO.builder()
                .type(MessageType.JOIN)
                .sender(msg.getSender())
                .content(msg.getSender() + " joined the room")
                .room(room)
                .avatarColor(msg.getAvatarColor())
                .sentAt(Instant.now().toString())   // ← String
                .build();
    }

    /** User sends a message — persisted to MySQL, broadcast to room */
    @MessageMapping("/chat/{room}/send")
    @SendTo("/topic/chat/{room}")
    public ChatMessageDTO send(
            @DestinationVariable String room,
            @Payload ChatMessageDTO msg) {

        msg.setRoom(room);
        msg.setType(MessageType.CHAT);
        return chatService.save(msg);   // sentAt set inside service
    }

    /** Ephemeral typing indicator — not persisted */
    @MessageMapping("/chat/{room}/typing")
    @SendTo("/topic/chat/{room}/typing")
    public ChatMessageDTO typing(
            @DestinationVariable String room,
            @Payload ChatMessageDTO msg) {

        return ChatMessageDTO.builder()
                .type(MessageType.TYPING)
                .sender(msg.getSender())
                .room(room)
                .sentAt(Instant.now().toString())   // ← String
                .build();
    }
}