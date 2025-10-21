package za.ac.cput.Service;

import za.ac.cput.Domain.ChatMessage;
import za.ac.cput.Domain.user.Parent;

import java.util.List;

public interface IChatMessageService extends IService<ChatMessage,Long>{
    List<ChatMessage> getAll();
}
