package tech.ruslo.server.service.role;

import tech.ruslo.server.database.entity.Role;

import java.util.List;

public interface RoleService {
    Role saveRole(Role role);

    List<Role> saveRoles(List<Role> roles);

    void addMember(long roleId, long memberId);
}