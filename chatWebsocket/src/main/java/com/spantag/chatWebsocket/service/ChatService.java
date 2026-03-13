package com.spantag.chatWebsocket.service;

import com.spantag.chatWebsocket.dto.ChatMessageDTO;
import com.spantag.chatWebsocket.model.ChatMessage;
import com.spantag.chatWebsocket.model.MessageType;
import com.spantag.chatWebsocket.repository.ChatMessageRepository;
import java.time.Instant;
import java.util.List;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ChatService {

    private static final int PAGE_SIZE = 50;

    private final ChatMessageRepository repo;

    public ChatService(ChatMessageRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public ChatMessageDTO save(ChatMessageDTO dto) {
        Instant now = Instant.now();

        ChatMessage entity = new ChatMessage();
        entity.setType(dto.getType());
        entity.setSender(dto.getSender());
        entity.setContent(dto.getContent());
        entity.setRoom(dto.getRoom());
        entity.setAvatarColor(dto.getAvatarColor());
        entity.setSentAt(now);

        ChatMessage saved = repo.save(entity);
        return toDTO(saved);
    }

    @Transactional(readOnly = true)
    public List<ChatMessageDTO> getHistory(String room) {
        return repo.findRecentByRoom(room, PageRequest.of(0, PAGE_SIZE))
                .getContent()
                .stream()
                .sorted((a, b) -> a.getSentAt().compareTo(b.getSentAt()))
                .map(this::toDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ChatMessageDTO> getHistoryAfter(String room, Instant after) {
        return repo.findByRoomAndTypeAndSentAtAfterOrderBySentAtAsc(room, MessageType.CHAT, after)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    private ChatMessageDTO toDTO(ChatMessage e) {
        return ChatMessageDTO.builder()
                .id(e.getId())
                .type(e.getType())
                .sender(e.getSender())
                .content(e.getContent())
                .room(e.getRoom())
                .avatarColor(e.getAvatarColor())
                .sentAt(e.getSentAt() != null ? e.getSentAt().toString() : null)  // ← String
                .build();
    }
}