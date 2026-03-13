package com.spantag.chatWebsocket.repository;

import com.spantag.chatWebsocket.model.ChatMessage;
import com.spantag.chatWebsocket.model.MessageType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;

@Repository
public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {

    @Query("SELECT m FROM ChatMessage m WHERE m.room = :room AND m.type = 'CHAT' ORDER BY m.sentAt DESC")
    Page<ChatMessage> findRecentByRoom(@Param("room") String room, Pageable pageable);

    List<ChatMessage> findByRoomAndTypeAndSentAtAfterOrderBySentAtAsc(
            String room, MessageType type, Instant after);
}
