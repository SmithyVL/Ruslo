package tech.ruslo.channel.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tech.ruslo.channel.dto.ChannelDto;
import tech.ruslo.channel.mapper.ChannelMapper;
import tech.ruslo.channel.service.channel.ChannelService;

import java.util.List;

import static tech.ruslo.channel.mapper.ChannelMapper.toDto;
import static tech.ruslo.channel.mapper.ChannelMapper.toEntity;

@Service
@RequiredArgsConstructor
public class ChannelHandler {
    private final ChannelService channelService;

    public ChannelDto save(ChannelDto channelDto) {
        return toDto(channelService.saveChannel(toEntity(channelDto)));
    }

    public List<ChannelDto> save(List<ChannelDto> channelDtos) {
        return channelService.saveChannels(channelDtos.stream().map(ChannelMapper::toEntity).toList())
                .stream()
                .map(ChannelMapper::toDto)
                .toList();
    }

    public void delete(Long id) {
        channelService.deleteChannel(id);
    }
}