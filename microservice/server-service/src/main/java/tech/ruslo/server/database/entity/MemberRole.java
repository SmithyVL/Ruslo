package tech.ruslo.server.database.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import tech.ruslo.core.database.BaseEntity;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "member_role")
public class MemberRole extends BaseEntity {
    @Column(name = "member_id", nullable = false)
    private long memberId;

    @Column(name = "role_id", nullable = false)
    private long roleId;
}