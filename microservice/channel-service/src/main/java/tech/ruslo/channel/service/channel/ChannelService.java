package tech.ruslo.channel.service.channel;

import tech.ruslo.channel.database.entity.Channel;

import java.util.List;

public interface ChannelService {
    Channel saveChannel(Channel channel);

    List<Channel> saveChannels(List<Channel> channels);

    void deleteChannel(Long id);
}