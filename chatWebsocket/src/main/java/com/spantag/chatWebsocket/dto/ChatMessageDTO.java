package com.spantag.chatWebsocket.dto;

import com.spantag.chatWebsocket.model.MessageType;

import java.util.Objects;

public class ChatMessageDTO {

    private Long        id;
    private MessageType type;
    private String      sender;
    private String      content;
    private String      room;
    private String      avatarColor;
    private String      sentAt;

  
    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {

        private Long        id;
        private MessageType type;
        private String      sender;
        private String      content;
        private String      room;
        private String      avatarColor;
        private String     sentAt;

        private Builder() {}

        public Builder id(Long id)                        { this.id = id;                   return this; }
        public Builder type(MessageType type)             { this.type = type;               return this; }
        public Builder sender(String sender)              { this.sender = sender;           return this; }
        public Builder content(String content)            { this.content = content;         return this; }
        public Builder room(String room)                  { this.room = room;               return this; }
        public Builder avatarColor(String avatarColor)    { this.avatarColor = avatarColor; return this; }
        public Builder sentAt(String sentAt)             { this.sentAt = sentAt;           return this; }

        public ChatMessageDTO build() {
            return new ChatMessageDTO(id, type, sender, content, room, avatarColor, sentAt);
        }
    }

    public ChatMessageDTO() {
        super();
    }

    public ChatMessageDTO(Long id, MessageType type, String sender, String content,
                          String room, String avatarColor, String sentAt) {
        super();
        this.id          = id;
        this.type        = type;
        this.sender      = sender;
        this.content     = content;
        this.room        = room;
        this.avatarColor = avatarColor;
        this.sentAt      = sentAt;
    }

    public Long getId()                            { return id; }
    public void setId(Long id)                     { this.id = id; }

    public MessageType getType()                   { return type; }
    public void setType(MessageType type)          { this.type = type; }

    public String getSender()                      { return sender; }
    public void setSender(String sender)           { this.sender = sender; }

    public String getContent()                     { return content; }
    public void setContent(String content)         { this.content = content; }

    public String getRoom()                        { return room; }
    public void setRoom(String room)               { this.room = room; }

    public String getAvatarColor()                 { return avatarColor; }
    public void setAvatarColor(String avatarColor) { this.avatarColor = avatarColor; }

    public String getSentAt()                     { return sentAt; }
    public void setSentAt(String sentAt)          { this.sentAt = sentAt; }

    @Override
    public int hashCode() {
        return Objects.hash(avatarColor, content, id, room, sender, sentAt, type);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ChatMessageDTO other = (ChatMessageDTO) obj;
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
        return "ChatMessageDTO [id=" + id + ", type=" + type + ", sender=" + sender
            + ", content=" + content + ", room=" + room
            + ", avatarColor=" + avatarColor + ", sentAt=" + sentAt + "]";
    }
}