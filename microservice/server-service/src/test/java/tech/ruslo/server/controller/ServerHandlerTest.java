package tech.ruslo.server.controller;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.TestConstructor;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;
import tech.ruslo.server.database.entity.Member;
import tech.ruslo.server.database.entity.Role;
import tech.ruslo.server.database.entity.Server;
import tech.ruslo.server.database.repository.MemberRepository;
import tech.ruslo.server.database.repository.MemberRoleRepository;
import tech.ruslo.server.database.repository.RoleRepository;
import tech.ruslo.server.database.repository.ServerRepository;
import tech.ruslo.server.dto.ServerDto;
import tech.ruslo.server.service.member.MemberService;
import tech.ruslo.server.service.member.MemberServiceImpl;
import tech.ruslo.server.service.role.RoleService;
import tech.ruslo.server.service.role.RoleServiceImpl;
import tech.ruslo.server.service.server.ServerService;
import tech.ruslo.server.service.server.ServerServiceImpl;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.context.TestConstructor.AutowireMode.ALL;

@SpringJUnitConfig(ServerHandlerTest.Config.class)
@TestConstructor(autowireMode = ALL)
class ServerHandlerTest {
    private static final ServerRepository SERVER_REPO = mock(ServerRepository.class);
    private static final MemberRepository MEMBER_REPO = mock(MemberRepository.class);
    private static final RoleRepository ROLE_REPO = mock(RoleRepository.class);
    private static final MemberRoleRepository MEMBER_ROLE_REPO = mock(MemberRoleRepository.class);

    @Autowired
    private ServerHandler serverHandler;

    @org.springframework.context.annotation.Configuration
    static class Config {
        @org.springframework.context.annotation.Bean
        static ServerRepository serverRepository() {
            return SERVER_REPO;
        }

        @org.springframework.context.annotation.Bean
        static MemberRepository memberRepository() {
            return MEMBER_REPO;
        }

        @org.springframework.context.annotation.Bean
        static RoleRepository roleRepository() {
            return ROLE_REPO;
        }

        @org.springframework.context.annotation.Bean
        static MemberRoleRepository memberRoleRepository() {
            return MEMBER_ROLE_REPO;
        }

        @org.springframework.context.annotation.Bean
        static MemberService memberService() {
            return new MemberServiceImpl(MEMBER_REPO);
        }

        @org.springframework.context.annotation.Bean
        static RoleService roleService() {
            return new RoleServiceImpl(ROLE_REPO, MEMBER_ROLE_REPO);
        }

        @org.springframework.context.annotation.Bean
        static ServerService serverService() {
            return new ServerServiceImpl(SERVER_REPO, roleService(), memberService());
        }

        @org.springframework.context.annotation.Bean
        static ServerHandler serverHandler(ServerService serverService) {
            return new ServerHandler(serverService);
        }
    }

    @Nested
    class SaveServer {
        @Test
        void valid_server_when_saves_then_returns_dto() {
            var saved = Server.builder().id(1L).ownerId(42L).name("guild").defaultRoleId(10L).build();
            when(SERVER_REPO.save(any(Server.class))).thenReturn(saved);

            var defaultRole = Role.builder().id(10L).build();
            when(ROLE_REPO.save(any(Role.class))).thenReturn(defaultRole);

            var ownerMember = Member.builder().id(5L).build();
            when(MEMBER_REPO.save(any(Member.class))).thenReturn(ownerMember);

            var result = serverHandler.save(new ServerDto(null, "guild", 42L, 0L));

            assertThat(result.id()).isEqualTo(1L);
            assertThat(result.name()).isEqualTo("guild");
            assertThat(result.ownerId()).isEqualTo(42L);
            assertThat(result.defaultRoleId()).isEqualTo(10L);
        }
    }

    @Nested
    class FindUserServers {
        @Test
        void valid_user_id_when_finds_then_returns_mapped_servers() {
            var members = List.of(
                    Member.builder().id(1L).serverId(1L).build(),
                    Member.builder().id(2L).serverId(2L).build()
            );
            when(MEMBER_REPO.findAllByUserId(42L)).thenReturn(members);

            var servers = List.of(
                    Server.builder().id(1L).ownerId(42L).name("a").defaultRoleId(10L).build(),
                    Server.builder().id(2L).ownerId(42L).name("b").defaultRoleId(11L).build()
            );
            when(SERVER_REPO.findAllById(any())).thenReturn(servers);

            var result = serverHandler.findUserServers(42L);

            assertThat(result).extracting(ServerDto::id).containsExactly(1L, 2L);
            assertThat(result).extracting(ServerDto::name).containsExactly("a", "b");
        }
    }
}
