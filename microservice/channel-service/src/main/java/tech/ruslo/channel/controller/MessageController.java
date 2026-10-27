package tech.ruslo.channel.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tech.ruslo.channel.dto.message.MessageClient;
import tech.ruslo.channel.dto.message.MessageDto;
import tech.ruslo.channel.dto.message.MessagesFindParams;

import java.util.List;

@Tag(name = "MessageController", description = "REST API контроллер для работы с сообщениями")
@RequiredArgsConstructor
@RestController
@RequestMapping("/messages")
public class MessageController implements MessageClient {
    private final MessageHandler messageHandler;

    @Operation(summary = "Сохранить сообщение")
    @PostMapping
    @Override
    public MessageDto save(@RequestBody MessageDto messageDto) {
        return messageHandler.save(messageDto);
    }

    @Operation(summary = "Получить страницу с сообщениями")
    @GetMapping
    @Override
    public List<MessageDto> find(@ModelAttribute MessagesFindParams params) {
        return messageHandler.find(params);
    }

    @Operation(summary = "Удалить сообщение")
    @DeleteMapping("/{id}")
    @Override
    public void delete(@PathVariable long id) {
        messageHandler.delete(id);
    }
}