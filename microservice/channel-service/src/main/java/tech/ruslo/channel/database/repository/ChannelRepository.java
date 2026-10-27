package tech.ruslo.channel.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tech.ruslo.channel.database.entity.Channel;

@Repository
public interface ChannelRepository extends JpaRepository<Channel, Long> {
    long countByServerIdAndParentIdIsNull(long serverId);

    long countByServerIdAndParentIdIsNotNull(long serverId);
}