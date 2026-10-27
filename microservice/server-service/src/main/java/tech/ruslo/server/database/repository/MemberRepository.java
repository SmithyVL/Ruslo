package tech.ruslo.server.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tech.ruslo.server.database.entity.Member;

import java.util.List;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
    List<Member> findAllByUserId(long userId);

    void deleteByUserIdAndServerId(long userId, long serverId);
}