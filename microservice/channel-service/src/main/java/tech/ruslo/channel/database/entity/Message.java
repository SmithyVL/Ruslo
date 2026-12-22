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
import org.hibernate.annotations.CreationTimestamp;
import tech.ruslo.core.database.BaseEntity;

import java.time.Instant;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "message", uniqueConstraints = {
        @UniqueConstraint(name = "uk_message_channel_position", columnNames = {"channel_id", "position"})
})
public class Message extends BaseEntity {
    @Column(name = "channel_id", nullable = false)
    private long channelId;

    @Column(name = "author_id", nullable = false)
    private long authorId;

    @Column(nullable = false)
    private String type;

    @Column(nullable = false)
    private String content;

    @Column(nullable = false)
    private long position;

    @Column(name = "created_date", nullable = false, columnDefinition = "timestamp with time zone")
    @CreationTimestamp
    private Instant createdDate;

    @Column(name = "updated_date", columnDefinition = "timestamp with time zone")
    private Instant updatedDate;
}