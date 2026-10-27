package tech.ruslo.channel.dto;

import java.util.List;

public interface ChannelClient {
    ChannelDto save(ChannelDto channel);

    List<ChannelDto> save(List<ChannelDto> channels);

    void delete(Long id);
}