package tech.ruslo.server.service.role;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.ruslo.server.database.entity.MemberRole;
import tech.ruslo.server.database.entity.Role;
import tech.ruslo.server.database.repository.MemberRoleRepository;
import tech.ruslo.server.database.repository.RoleRepository;

import java.util.List;

@RequiredArgsConstructor
@Service
public class RoleServiceImpl implements RoleService {
    private final RoleRepository roleRepository;
    private final MemberRoleRepository memberRoleRepository;

    @Override
    @Transactional
    public Role saveRole(Role role) {
        return roleRepository.save(role);
    }

    @Override
    @Transactional
    public List<Role> saveRoles(List<Role> roles) {
        return roleRepository.saveAll(roles);
    }

    @Override
    @Transactional
    public void addMember(long roleId, long memberId) {
        memberRoleRepository.save(MemberRole.builder()
                .memberId(memberId)
                .roleId(roleId)
                .build());
    }
}