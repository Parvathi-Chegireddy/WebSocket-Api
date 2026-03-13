package com.spantag.chatWebsocket.config;

import com.spantag.chatWebsocket.dto.ChatMessageDTO;
import com.spantag.chatWebsocket.model.MessageType;
import java.time.Instant;
import java.util.Map;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.SimpMessageSendingOperations;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionConnectedEvent;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

@Component
public class WebSocketEventListener {

    private final SimpMessageSendingOperations messagingTemplate;

    public WebSocketEventListener(SimpMessageSendingOperations messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @EventListener
    public void onConnect(SessionConnectedEvent event) {
        // connection established — no action needed
    }

    @EventListener
    public void onDisconnect(SessionDisconnectEvent event) {
        StompHeaderAccessor accessor = StompHeaderAccessor.wrap(event.getMessage());
        Map<String, Object> attrs = accessor.getSessionAttributes();
        if (attrs == null) return;

        String username = (String) attrs.get("username");
        String room     = (String) attrs.get("room");
        String color    = (String) attrs.get("avatarColor");

        if (username != null && room != null) {
            ChatMessageDTO leaveMsg = ChatMessageDTO.builder()
                    .type(MessageType.LEAVE)
                    .sender(username)
                    .content(username + " left the chat")
                    .room(room)
                    .avatarColor(color)
                    .sentAt(Instant.now().toString())  
                    .build();

            messagingTemplate.convertAndSend("/topic/chat/" + room, leaveMsg);
        }
    }
}