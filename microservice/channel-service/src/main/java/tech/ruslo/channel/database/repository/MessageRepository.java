package tech.ruslo.channel.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tech.ruslo.channel.database.entity.Message;

import java.util.List;

@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {
    @Query("select m from Message m where m.channelId = :channelId and m.position >= :start and m.position <= :end " +
            "order by m.position desc")
    List<Message> findPageMessages(@Param("channelId") long channelId,
                                   @Param("start") long start,
                                   @Param("end") long end);

    long countByChannelId(long channelId);
}