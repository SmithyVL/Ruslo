package tech.ruslo.channel.database.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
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
@Table(uniqueConstraints = {
        @UniqueConstraint(name = "uk_channel_server_position", columnNames = {"server_id", "position"})
})
public class Channel extends BaseEntity {
    @Column(nullable = false)
    private String type;

    @Column(nullable = false)
    private long serverId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private long position;

    @Column
    private Long parentId;
}