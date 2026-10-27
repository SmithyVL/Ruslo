package tech.ruslo.channel.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tech.ruslo.channel.dto.message.MessageDto;
import tech.ruslo.channel.dto.message.MessagesFindParams;
import tech.ruslo.channel.mapper.MessageMapper;
import tech.ruslo.channel.service.message.MessageService;

import java.util.List;

import static tech.ruslo.channel.dto.message.MessagesFindParams.DEFAULT_LIMIT;

@RequiredArgsConstructor
@Service
public class MessageHandler {
    private final MessageService messageService;

    public MessageDto save(MessageDto messageDto) {
        return MessageMapper.toDto(messageService.saveMessage(MessageMapper.toEntity(messageDto)));
    }

    public List<MessageDto> find(MessagesFindParams params) {
        var resolved = withDefaultLimit(params);
        return messageService.findMessages(resolved).stream()
                .map(MessageMapper::toDto)
                .toList();
    }

    public void delete(long id) {
        messageService.deleteMessage(id);
    }

    private MessagesFindParams withDefaultLimit(MessagesFindParams params) {
        var limit = params.limit() > 0 ? params.limit() : DEFAULT_LIMIT;
        return new MessagesFindParams(params.channelId(), params.around(), params.before(), params.after(), limit);
    }
}