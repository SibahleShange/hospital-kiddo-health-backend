package za.ac.cput.Domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import za.ac.cput.Domain.user.Child;
import za.ac.cput.Domain.user.User;

import java.time.LocalDateTime;

@Entity
public class ChatMessage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long messageId;
    private String content;
    private LocalDateTime sentAt;
    private Boolean isRead = false;

    @ManyToOne
    @JoinColumn(name = "sender_id")
    @JsonIgnoreProperties({"contact", "address"})
    private User sender;

    @ManyToOne
    @JoinColumn(name = "receiver_id")
    @JsonIgnoreProperties({"contact", "address"})
    private User receiver;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "child_id", nullable = false)
    @JsonIgnoreProperties({"medicalRecords", "appointments", "parent"})
    private Child child;


    public ChatMessage() {
        this.sentAt = LocalDateTime.now();

    }

    public ChatMessage(Builder builder) {
        this.messageId = builder.messageId;
        this.content = builder.content;
        this.sentAt = builder.sentAt;
        this.isRead = builder.isRead; // Add to builder constructor
        this.sender = builder.sender;
        this.receiver = builder.receiver;
        this.child = builder.child;

    }

    public Long getMessageId() {
        return messageId;
    }

    public String getContent() {
        return content;
    }

    public LocalDateTime getSentAt() {
        return sentAt;
    }

    public User getSender() {
        return sender;
    }

    public User getReceiver() {
        return receiver;
    }
    public Boolean getIsRead() {
        return isRead;
    }

    public Child getChild() { return child; }


    @Override
    public String toString() {
        return "ChatMessage{" +
                "messageId=" + messageId +
                ", content='" + content + '\'' +
                ", sentAt=" + sentAt +
                ", isRead=" + isRead + // Add this line

                ", senderId=" + (sender != null ? sender.getUserId() : null) +
                ", receiverId=" + (receiver != null ? receiver.getUserId() : null) +


                '}';
    }

    public static class Builder {
        private Long messageId;
        private String content;
        private LocalDateTime sentAt;
        private User sender;
        private User receiver;
        private Child child;
        private boolean isRead = false;



        public Builder setMessageId(Long messageId) {
            this.messageId = messageId;
            return this;
        }

        public Builder setContent(String content) {
            this.content = content;
            return this;
        }

        public Builder setSentAt(LocalDateTime sentAt) {
            this.sentAt = sentAt;
            return this;
        }

        public Builder setSender(User sender) {
            this.sender = sender;
            return this;
        }

        public Builder setReceiver(User receiver) {
            this.receiver = receiver;
            return this;
        }
        public Builder setChild(Child child) {
            this.child = child;
            return this;
        }
        public Builder setIsRead(boolean isRead) {
            this.isRead = isRead;
            return this;
        }
        public Builder copy(ChatMessage chatMessage) {
            this.messageId = chatMessage.messageId;
            this.content = chatMessage.content;
            this.sentAt = chatMessage.sentAt;
            this.sender = chatMessage.sender;
            this.receiver = chatMessage.receiver;
            this.child = chatMessage.child;
            this.isRead = chatMessage.isRead;

            return this;
        }

        public ChatMessage build() {
            return new ChatMessage(this);
        }
    }
}
