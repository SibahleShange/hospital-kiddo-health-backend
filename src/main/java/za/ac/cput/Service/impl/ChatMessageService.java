package za.ac.cput.Service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import za.ac.cput.Domain.ChatMessage;
import za.ac.cput.Repository.ChatMessageRepository;
import za.ac.cput.Service.IChatMessageService;

import java.util.List;

@Service
public class ChatMessageService implements IChatMessageService {

    private ChatMessageRepository chatMessageRepository;

    @Autowired
    public ChatMessageService(ChatMessageRepository chatMessageRepository) {
        this.chatMessageRepository = chatMessageRepository;
    }

    @Override
    public ChatMessage create(ChatMessage chatMessage) {
        return this.chatMessageRepository.save(chatMessage);
    }

    @Override
    public ChatMessage read(Long id) {
        return this.chatMessageRepository.findById(id).orElse(null);
    }

    @Override
    public ChatMessage delete(Long id) {
        ChatMessage chatMessage = this.chatMessageRepository.findById(id).orElse(null);
        if (chatMessage != null) {
            this.chatMessageRepository.delete(chatMessage);
        }
        return chatMessage;
    }

    @Override
    public ChatMessage update(ChatMessage chatMessage) {
        return this.chatMessageRepository.save(chatMessage);
    }

    @Override
    public List<ChatMessage> getAll() {
        return this.chatMessageRepository.findAll();
    }
    public List<ChatMessage> getConversation(Long childId, Long user1Id, Long user2Id) {
        return chatMessageRepository.findByChildChildIdAndSenderUserIdAndReceiverUserIdOrChildChildIdAndSenderUserIdAndReceiverUserIdOrderBySentAtAsc(
                childId, user1Id, user2Id, childId, user2Id, user1Id);
    }

    public List<ChatMessage> getUserMessages(Long userId) {
        return chatMessageRepository.findBySenderUserIdOrReceiverUserIdOrderBySentAtDesc(userId, userId);
    }

    public List<ChatMessage> getUnreadMessages(Long userId) {
        return chatMessageRepository.findByReceiverUserIdAndIsReadFalse(userId);
    }

    // New method to get distinct child IDs for a user
    public List<Long> getDistinctChildIdsByUserId(Long userId) {
        return chatMessageRepository.findDistinctChildIdsByUserId(userId);
    }

    // New method to get conversation for specific user and child
    public List<ChatMessage> getConversationForUserAndChild(Long userId, Long childId) {
        return chatMessageRepository.findByChildChildIdAndSenderUserIdOrChildChildIdAndReceiverUserIdOrderBySentAtAsc(
                childId, userId);
    }

    public void markMessagesAsRead(Long childId, Long userId, Long otherUserId) {
        try {
            System.out.println("Marking messages as read - Child: " + childId + ", User: " + userId + ", Other User: " + otherUserId);

            List<ChatMessage> unreadMessages = chatMessageRepository.findByReceiverUserIdAndIsReadFalse(userId);
            System.out.println("Found " + unreadMessages.size() + " unread messages");

            int updatedCount = 0;
            for (ChatMessage message : unreadMessages) {
                if (message == null || message.getChild() == null || message.getSender() == null) {
                    continue;
                }

                if (childId.equals(message.getChild().getChildId()) &&
                        otherUserId.equals(message.getSender().getUserId())) {

                    // Use Builder pattern to update
                    ChatMessage updatedMessage = new ChatMessage.Builder()
                            .setMessageId(message.getMessageId())
                            .setContent(message.getContent())
                            .setSentAt(message.getSentAt())
                            .setSender(message.getSender())
                            .setReceiver(message.getReceiver())
                            .setChild(message.getChild())
                            .setIsRead(true)
                            .build();

                    chatMessageRepository.save(updatedMessage);
                    updatedCount++;
                }
            }
            System.out.println("Successfully marked " + updatedCount + " messages as read");

        } catch (Exception e) {
            System.out.println("Error in markMessagesAsRead: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Specific method for doctors to mark messages as read
    public void markMessagesAsReadForDoctor(Long childId, Long doctorId, Long parentId) {
        try {
            System.out.println("Marking messages as read for doctor - Child: " + childId + ", Doctor: " + doctorId + ", Parent: " + parentId);

            // Find unread messages sent by parent to doctor about specific child
            List<ChatMessage> unreadMessages = chatMessageRepository.findByChildChildIdAndSenderUserIdAndReceiverUserIdAndIsReadFalse(
                    childId, parentId, doctorId);

            System.out.println("Found " + unreadMessages.size() + " unread messages from parent to doctor");

            for (ChatMessage message : unreadMessages) {
                ChatMessage updatedMessage = new ChatMessage.Builder()
                        .setMessageId(message.getMessageId())
                        .setContent(message.getContent())
                        .setSentAt(message.getSentAt())
                        .setSender(message.getSender())
                        .setReceiver(message.getReceiver())
                        .setChild(message.getChild())
                        .setIsRead(true)
                        .build();

                chatMessageRepository.save(updatedMessage);
            }
            System.out.println("Successfully marked " + unreadMessages.size() + " messages as read for doctor");

        } catch (Exception e) {
            System.out.println("Error in markMessagesAsReadForDoctor: " + e.getMessage());
            e.printStackTrace();
        }
    }
}