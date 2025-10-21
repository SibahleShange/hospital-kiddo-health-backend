package za.ac.cput.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import za.ac.cput.Domain.ChatMessage;
import za.ac.cput.Repository.ChatMessageRepository;
import za.ac.cput.Service.impl.ChatMessageService;

import java.util.List;

@RestController
@RequestMapping("/chat")
@CrossOrigin(origins = "http://localhost:3000")
public class ChatMessageController {

    private final ChatMessageService service;

    private final ChatMessageRepository chatMessageRepository;
@Autowired
    public ChatMessageController(ChatMessageService service, ChatMessageRepository chatMessageRepository) {
        this.service = service;
        this.chatMessageRepository = chatMessageRepository;
    }

    // CREATE
    @PostMapping("/create")
    public ChatMessage create(@RequestBody ChatMessage chatMessage) {
        return service.create(chatMessage);
    }

    // READ by ID
    @GetMapping("/read/{id}")
    public ChatMessage read(@PathVariable Long id) {
        return service.read(id);
    }

    // UPDATE
    @PutMapping("/update")
    public ChatMessage update(@RequestBody ChatMessage chatMessage) {
        return service.update(chatMessage);
    }

    // DELETE
    @DeleteMapping("/delete/{id}")
    public boolean delete(@PathVariable Long id) {
        ChatMessage message = service.delete(id);
        return message != null;
    }

    // GET ALL messages
    @GetMapping("/getAll")
    public List<ChatMessage> getAll() {
        return service.getAll();
    }

    // === NEW ENDPOINTS FOR CHAT FUNCTIONALITY ===

    // Get conversation between two users about a specific child
    @GetMapping("/conversation/child/{childId}/users/{user1Id}/{user2Id}")
    public List<ChatMessage> getConversation(
            @PathVariable Long childId,
            @PathVariable Long user1Id,
            @PathVariable Long user2Id) {
        return service.getConversation(childId, user1Id, user2Id);
    }

    // Get all messages for a user (for doctor's general inbox)
    @GetMapping("/user/{userId}")
    public List<ChatMessage> getUserMessages(@PathVariable Long userId) {
        return service.getUserMessages(userId);
    }

    // Get parent's messages grouped by child
    @GetMapping("/parent/{parentId}/children")
    public List<Long> getParentConversationChildren(@PathVariable Long parentId) {
        return service.getDistinctChildIdsByUserId(parentId);
    }

    // Get parent's messages for a specific child
    @GetMapping("/parent/{parentId}/child/{childId}")
    public List<ChatMessage> getParentChildMessages(
            @PathVariable Long parentId,
            @PathVariable Long childId) {
        return service.getConversationForUserAndChild(parentId, childId);
    }

    // Get unread messages for a user
    @GetMapping("/user/{userId}/unread")
    public List<ChatMessage> getUnreadMessages(@PathVariable Long userId) {
        return service.getUnreadMessages(userId);
    }

    // Mark messages as read (when user views a conversation)
    @PutMapping("/mark-read/child/{childId}/user/{userId}/other/{otherUserId}")
    public ResponseEntity<String> markMessagesAsRead(
            @PathVariable Long childId,
            @PathVariable Long userId,
            @PathVariable Long otherUserId) {
        service.markMessagesAsRead(childId, userId, otherUserId);
        return ResponseEntity.ok("Messages marked as read");
    }

    // Parent-initiated chat: Parent sends message from dashboard
    @PostMapping("/parent/send")
    public ChatMessage parentSendMessage(
            @RequestParam Long childId,
            @RequestParam Long parentId,
            @RequestParam Long doctorId,
            @RequestBody String content) {
        // You'll need to implement this method in service or handle it here
        // For now, using the generic create endpoint
        ChatMessage message = new ChatMessage.Builder()
                .setContent(content)
                // You'll need to set sender, receiver, child, etc.
                .build();
        return service.create(message);
    }

    // Doctor-initiated chat: Doctor sends message from child's profile
    @PostMapping("/doctor/send-from-child")
    public ChatMessage doctorSendFromChildProfile(
            @RequestParam Long childId,
            @RequestParam Long doctorId,
            @RequestBody String content) {
        // You'll need to implement this method in service or handle it here
        ChatMessage message = new ChatMessage.Builder()
                .setContent(content)
                // You'll need to set sender, receiver, child, etc.
                .build();
        return service.create(message);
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