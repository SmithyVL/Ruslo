package tech.ruslo.channel.service.channel;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.ruslo.channel.database.entity.Channel;
import tech.ruslo.channel.database.repository.ChannelRepository;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ChannelServiceImpl implements ChannelService {
    private final ChannelRepository channelRepository;

    @Override
    @Transactional
    public Channel saveChannel(Channel channel) {
        channel.setPosition(countChannels(channel));
        return channelRepository.save(channel);
    }

    @Override
    @Transactional
    public List<Channel> saveChannels(List<Channel> channels) {
        return channelRepository.saveAll(channels);
    }

    @Override
    public void deleteChannel(Long id) {
        channelRepository.deleteById(id);
    }

    private long countChannels(Channel channel) {
        if (channel.getParentId() == null) {
            return channelRepository.countByServerIdAndParentIdIsNull(channel.getServerId());
        }

        return channelRepository.countByServerIdAndParentIdIsNotNull(channel.getServerId());
    }
}