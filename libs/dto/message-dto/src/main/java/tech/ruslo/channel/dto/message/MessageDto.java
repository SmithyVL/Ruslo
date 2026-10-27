package tech.ruslo.channel.dto.message;

import com.fasterxml.jackson.annotation.JsonFormat;
import tech.ruslo.channel.dto.message.enumerations.MessageTypes;

import java.time.Instant;

import static tech.ruslo.date.format.InstantConstants.INSTANT_FORMAT;
import static tech.ruslo.date.format.InstantConstants.INSTANT_TIMEZONE;

public record MessageDto(
        Long id,
        long channelId,
        long authorId,
        MessageTypes type,
        String content,
        @JsonFormat(pattern = INSTANT_FORMAT, timezone = INSTANT_TIMEZONE)
        Instant createdDate,
        @JsonFormat(pattern = INSTANT_FORMAT, timezone = INSTANT_TIMEZONE)
        Instant updatedDate
) {
}