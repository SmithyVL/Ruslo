package tech.ruslo.server.service.member;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.ruslo.server.database.entity.Member;
import tech.ruslo.server.database.repository.MemberRepository;

import java.util.List;

@RequiredArgsConstructor
@Service
public class MemberServiceImpl implements MemberService {
    private final MemberRepository memberRepository;

    @Override
    @Transactional
    public Member saveMember(Member member) {
        return memberRepository.save(member);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Member> findUserMembers(long userId) {
        return memberRepository.findAllByUserId(userId);
    }

    @Override
    @Transactional
    public void removeMember(long userId, long serverId) {
        memberRepository.deleteByUserIdAndServerId(userId, serverId);
    }
}