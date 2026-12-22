package tech.ruslo.server.database.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.CreationTimestamp;
import tech.ruslo.core.database.BaseEntity;

import java.time.Instant;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "member")
public class Member extends BaseEntity {
    @Column(name = "server_id", nullable = false)
    private long serverId;

    @Column(name = "user_id", nullable = false)
    private long userId;

    @Column(name = "joining_date", nullable = false, columnDefinition = "timestamp with time zone")
    @CreationTimestamp
    private Instant joiningDate;
}