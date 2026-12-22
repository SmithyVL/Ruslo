package tech.ruslo.server.controller;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.test.context.TestConstructor;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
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
import static org.mockito.Mockito.when;
import static org.springframework.test.context.TestConstructor.AutowireMode.ALL;

@SpringJUnitConfig(ServerHandlerTest.Config.class)
@TestConstructor(autowireMode = ALL)
class ServerHandlerTest {
    @MockitoBean
    private ServerRepository serverRepository;

    @MockitoBean
    private MemberRepository memberRepository;

    @MockitoBean
    private RoleRepository roleRepository;

    @MockitoBean
    private MemberRoleRepository memberRoleRepository;

    @Autowired
    private ServerHandler handler;

    @Configuration
    static class Config {
        @Bean
        static MemberService memberService(MemberRepository memberRepository) {
            return new MemberServiceImpl(memberRepository);
        }

        @Bean
        static RoleService roleService(RoleRepository roleRepository, MemberRoleRepository memberRoleRepository) {
            return new RoleServiceImpl(roleRepository, memberRoleRepository);
        }

        @Bean
        static ServerService serverService(
                ServerRepository serverRepository,
                RoleService roleService,
                MemberService memberService
        ) {
            return new ServerServiceImpl(serverRepository, roleService, memberService);
        }

        @Bean
        static ServerHandler serverHandler(ServerService serverService) {
            return new ServerHandler(serverService);
        }
    }

    @Nested
    class SaveServer {
        @Test
        void valid_server_when_saves_then_returns_dto() {
            var saved = Server.builder().id(1L).ownerId(42L).name("guild").defaultRoleId(10L).build();
            when(serverRepository.save(any(Server.class))).thenReturn(saved);

            var defaultRole = Role.builder().id(10L).build();
            when(roleRepository.save(any(Role.class))).thenReturn(defaultRole);

            var ownerMember = Member.builder().id(5L).build();
            when(memberRepository.save(any(Member.class))).thenReturn(ownerMember);

            var result = handler.save(new ServerDto(null, "guild", 42L, 0L));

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
            when(memberRepository.findAllByUserId(42L)).thenReturn(members);

            var servers = List.of(
                    Server.builder().id(1L).ownerId(42L).name("a").defaultRoleId(10L).build(),
                    Server.builder().id(2L).ownerId(42L).name("b").defaultRoleId(11L).build()
            );
            when(serverRepository.findAllById(any())).thenReturn(servers);

            var result = handler.findUserServers(42L);

            assertThat(result).extracting(ServerDto::id).containsExactly(1L, 2L);
            assertThat(result).extracting(ServerDto::name).containsExactly("a", "b");
        }
    }
}