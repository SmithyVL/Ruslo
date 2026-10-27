package tech.ruslo.server.service.server;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.ruslo.server.database.entity.Member;
import tech.ruslo.server.database.entity.Role;
import tech.ruslo.server.database.entity.Server;
import tech.ruslo.server.database.repository.ServerRepository;
import tech.ruslo.server.service.member.MemberService;
import tech.ruslo.server.service.role.RoleService;

import java.util.List;

import static tech.ruslo.server.database.entity.RoleDefaults.NAME;
import static tech.ruslo.server.database.entity.RoleDefaults.POSITION;
import static tech.ruslo.server.dto.role.enumerations.Permissions.defaultGrantedMask;

@RequiredArgsConstructor
@Service
public class ServerServiceImpl implements ServerService {
    private final ServerRepository serverRepository;
    private final RoleService roleService;
    private final MemberService memberService;

    @Override
    @Transactional
    public Server saveServer(Server server) {
        if (server.getId() == null) {
            var saved = serverRepository.save(server);
            var defaultRole = saveDefaultRole(saved.getId());
            var ownerMember = saveOwnerMember(saved.getId(), saved.getOwnerId());
            roleService.addMember(defaultRole.getId(), ownerMember.getId());
            saved.setDefaultRoleId(defaultRole.getId());
            return serverRepository.save(saved);
        }
        return serverRepository.save(server);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Server> findUserServers(long userId) {
        List<Long> serverIds = memberService.findUserMembers(userId).stream()
                .map(Member::getServerId)
                .toList();
        return serverRepository.findAllById(serverIds);
    }

    private Role saveDefaultRole(long serverId) {
        var role = Role.builder()
                .serverId(serverId)
                .name(NAME)
                .permissions(Long.toString(defaultGrantedMask()))
                .position(POSITION)
                .build();
        return roleService.saveRole(role);
    }

    private Member saveOwnerMember(long serverId, long ownerId) {
        return memberService.saveMember(Member.builder()
                .serverId(serverId)
                .userId(ownerId)
                .build());
    }
}