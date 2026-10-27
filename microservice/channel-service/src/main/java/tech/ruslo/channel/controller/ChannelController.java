package tech.ruslo.channel.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tech.ruslo.channel.dto.ChannelClient;
import tech.ruslo.channel.dto.ChannelDto;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/channels")
public class ChannelController implements ChannelClient {
    private final ChannelHandler channelHandler;

    @PostMapping
    @Override
    public ChannelDto save(@RequestBody ChannelDto channelDto) {
        return channelHandler.save(channelDto);
    }

    @PostMapping("/batch")
    @Override
    public List<ChannelDto> save(@RequestBody List<ChannelDto> channelDtos) {
        return channelHandler.save(channelDtos);
    }

    @DeleteMapping("/{id}")
    @Override
    public void delete(@PathVariable Long id) {
        channelHandler.delete(id);
    }
}