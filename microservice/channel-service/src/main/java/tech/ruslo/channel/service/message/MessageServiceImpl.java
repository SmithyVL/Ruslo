package tech.ruslo.channel.service.message;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.ruslo.channel.database.entity.Message;
import tech.ruslo.channel.database.repository.MessageRepository;
import tech.ruslo.channel.dto.message.MessagesFindParams;
import tech.ruslo.core.exceptions.NotFoundException;

import java.util.List;

import static java.lang.Math.max;
import static tech.ruslo.channel.exception.ChannelErrors.MESSAGE_NOT_FOUND;

@RequiredArgsConstructor
@Service
public class MessageServiceImpl implements MessageService {
    private static final long MIN_POSITION = 0;
    private static final int MIN_LIMIT = 1;

    private final MessageRepository messageRepository;

    @Override
    @Transactional
    public Message saveMessage(Message message) {
        message.setPosition(messageRepository.countByChannelId(message.getChannelId()));
        return messageRepository.save(message);
    }

    @Override
    public List<Message> findMessages(MessagesFindParams params) {
        var bounds = findBounds(params);
        return messageRepository.findPageMessages(params.channelId(), bounds.start(), bounds.end());
    }

    @Override
    public void deleteMessage(Long id) {
        messageRepository.deleteById(id);
    }

    private Bounds findBounds(MessagesFindParams params) {
        var limit = max(params.limit(), MIN_LIMIT);
        if (params.before() != null) {
            var end = findPositionOrThrow(params.before());
            return new Bounds(max(end - limit, MIN_POSITION), end);
        }
        if (params.after() != null) {
            var start = findPositionOrThrow(params.after());
            return new Bounds(start, start + limit);
        }
        if (params.around() != null) {
            var position = findPositionOrThrow(params.around());
            return new Bounds(max(position - limit, MIN_POSITION), position + limit);
        }
        var end = messageRepository.countByChannelId(params.channelId());
        return new Bounds(max(end - limit, MIN_POSITION), end);
    }

    private long findPositionOrThrow(Long id) {
        return messageRepository.findById(id)
                .orElseThrow(() -> new NotFoundException(MESSAGE_NOT_FOUND.format(id)))
                .getPosition();
    }

    private record Bounds(long start, long end) {
    }
}