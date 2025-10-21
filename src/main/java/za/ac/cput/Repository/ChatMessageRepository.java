package za.ac.cput.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import za.ac.cput.Domain.ChatMessage;

import java.util.List;

@Repository
public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {
    // Get conversation between two users about a specific child
    List<ChatMessage> findByChildChildIdAndSenderUserIdAndReceiverUserIdOrChildChildIdAndSenderUserIdAndReceiverUserIdOrderBySentAtAsc(
            Long childId, Long user1Id, Long user2Id, Long childId2, Long user2Id2, Long user1Id2);

    // Get all messages for a user (both sent and received)
    List<ChatMessage> findBySenderUserIdOrReceiverUserIdOrderBySentAtDesc(Long senderId, Long receiverId);

    // Get unread messages for a user
    List<ChatMessage> findByReceiverUserIdAndIsReadFalse(Long receiverId);

    // Get conversations grouped by child and other user
    @Query("SELECT DISTINCT cm.child.childId FROM ChatMessage cm WHERE cm.sender.userId = :userId OR cm.receiver.userId = :userId")
    List<Long> findDistinctChildIdsByUserId(@Param("userId") Long userId);

    // New method for getting conversation for user and child
    @Query("SELECT cm FROM ChatMessage cm WHERE (cm.child.childId = :childId AND cm.sender.userId = :userId) OR (cm.child.childId = :childId AND cm.receiver.userId = :userId) ORDER BY cm.sentAt ASC")
    List<ChatMessage> findByChildChildIdAndSenderUserIdOrChildChildIdAndReceiverUserIdOrderBySentAtAsc(
            @Param("childId") Long childId, @Param("userId") Long userId);
    // Find unread messages from specific parent to specific doctor about specific child
    List<ChatMessage> findByChildChildIdAndSenderUserIdAndReceiverUserIdAndIsReadFalse(
            Long childId, Long senderId, Long receiverId);
}
