package tech.ruslo.channel.dto.message;

import java.util.List;

public interface MessageClient {
    MessageDto save(MessageDto message);

    List<MessageDto> find(MessagesFindParams params);

    void delete(long id);
}