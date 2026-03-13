package com.spantag.chatWebsocket.model;

import jakarta.persistence.*;

import java.time.Instant;
import java.util.Objects;

@Entity
@Table(
    name = "chat_messages",
    indexes = {
        @Index(name = "idx_room_sent", columnList = "room, sent_at"),
        @Index(name = "idx_sender",    columnList = "sender")
    }
)
public class ChatMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private MessageType type;

    @Column(nullable = false, length = 50)
    private String sender;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    @Column(nullable = false, length = 50)
    private String room;

    @Column(name = "avatar_color", length = 10)
    private String avatarColor;

    @Column(name = "sent_at", nullable = false)
    private Instant sentAt;

    public ChatMessage() {
        super();
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private Long id;
        private MessageType type;
        private String sender;
        private String content;
        private String room;
        private String avatarColor;
        private Instant sentAt;

        private Builder() {}

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder type(MessageType type) {
            this.type = type;
            return this;
        }

        public Builder sender(String sender) {
            this.sender = sender;
            return this;
        }

        public Builder content(String content) {
            this.content = content;
            return this;
        }

        public Builder room(String room) {
            this.room = room;
            return this;
        }

        public Builder avatarColor(String avatarColor) {
            this.avatarColor = avatarColor;
            return this;
        }

        public Builder sentAt(Instant sentAt) {
            this.sentAt = sentAt;
            return this;
        }

        public ChatMessage build() {
            return new ChatMessage(id, type, sender, content, room, avatarColor, sentAt);
        }
    }

    @PrePersist
    protected void prePersist() {
        if (sentAt == null) sentAt = Instant.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public MessageType getType() { return type; }
    public void setType(MessageType type) { this.type = type; }

    public String getSender() { return sender; }
    public void setSender(String sender) { this.sender = sender; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getRoom() { return room; }
    public void setRoom(String room) { this.room = room; }

    public String getAvatarColor() { return avatarColor; }
    public void setAvatarColor(String avatarColor) { this.avatarColor = avatarColor; }

    public Instant getSentAt() { return sentAt; }
    public void setSentAt(Instant sentAt) { this.sentAt = sentAt; }

    public ChatMessage(Long id, MessageType type, String sender, String content,
                       String room, String avatarColor, Instant sentAt) {
        super();
        this.id = id;
        this.type = type;
        this.sender = sender;
        this.content = content;
        this.room = room;
        this.avatarColor = avatarColor;
        this.sentAt = sentAt;
    }

    @Override
    public int hashCode() {
        return Objects.hash(avatarColor, content, id, room, sender, sentAt, type);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ChatMessage other = (ChatMessage) obj;
        return Objects.equals(avatarColor, other.avatarColor)
            && Objects.equals(content, other.content)
            && Objects.equals(id, other.id)
            && Objects.equals(room, other.room)
            && Objects.equals(sender, other.sender)
            && Objects.equals(sentAt, other.sentAt)
            && type == other.type;
    }

    @Override
    public String toString() {
        return "ChatMessage [id=" + id + ", type=" + type + ", sender=" + sender
            + ", content=" + content + ", room=" + room
            + ", avatarColor=" + avatarColor + ", sentAt=" + sentAt + "]";
    }
}