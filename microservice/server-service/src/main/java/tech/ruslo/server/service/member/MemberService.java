package tech.ruslo.server.service.member;

import tech.ruslo.server.database.entity.Member;

import java.util.List;

public interface MemberService {
    Member saveMember(Member member);

    List<Member> findUserMembers(long userId);

    void removeMember(long userId, long serverId);
}