package tech.ruslo.server.controller;

import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.test.context.TestConstructor;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.junit.jupiter.SpringJUnitConfig;
import tech.ruslo.server.database.repository.MemberRepository;
import tech.ruslo.server.service.member.MemberServiceImpl;

import static org.mockito.Mockito.verify;
import static org.springframework.test.context.TestConstructor.AutowireMode.ALL;

@SpringJUnitConfig(classes = {MemberHandler.class, MemberServiceImpl.class})
@RequiredArgsConstructor
@TestConstructor(autowireMode = ALL)
class MemberHandlerTest {
    private final MemberHandler memberHandler;

    @MockitoBean
    private final MemberRepository memberRepository;

    @Nested
    class DeleteMember {
        @Test
        void valid_member_when_deletes_then_removes_from_server() {
            memberHandler.delete(7L, 3L);

            verify(memberRepository).deleteByUserIdAndServerId(7L, 3L);
        }
    }
}
