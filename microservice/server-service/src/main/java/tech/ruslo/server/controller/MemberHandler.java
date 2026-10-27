package tech.ruslo.server.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tech.ruslo.server.service.member.MemberService;

@RequiredArgsConstructor
@Service
public class MemberHandler {
    private final MemberService memberService;

    public void delete(long userId, long serverId) {
        memberService.removeMember(userId, serverId);
    }
}