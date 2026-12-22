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
@Table(name = "role")
public class Role extends BaseEntity {
    @Column(name = "server_id", nullable = false)
    private long serverId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String permissions;

    @Column(nullable = false)
    private long position;

    @Column(name = "created_date", nullable = false, columnDefinition = "timestamp with time zone")
    @CreationTimestamp
    private Instant createdDate;
}