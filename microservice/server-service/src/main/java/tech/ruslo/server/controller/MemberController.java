package tech.ruslo.server.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tech.ruslo.server.dto.member.MemberClient;

@RequiredArgsConstructor
@RestController
@RequestMapping("/servers/{serverId}/members")
public class MemberController implements MemberClient {
    private final MemberHandler memberHandler;

    @DeleteMapping("/{userId}")
    @Override
    public void delete(@PathVariable long userId, @PathVariable long serverId) {
        memberHandler.delete(userId, serverId);
    }
}