package tech.ruslo.channel.service.message;

import tech.ruslo.channel.database.entity.Message;
import tech.ruslo.channel.dto.message.MessagesFindParams;

import java.util.List;

public interface MessageService {
    Message saveMessage(Message message);

    List<Message> findMessages(MessagesFindParams params);

    void deleteMessage(Long id);
}