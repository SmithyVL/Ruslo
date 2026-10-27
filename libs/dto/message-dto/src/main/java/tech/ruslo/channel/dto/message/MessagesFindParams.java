package tech.ruslo.channel.dto.message;

public record MessagesFindParams(
        Long channelId,
        Long around,
        Long before,
        Long after,
        int limit
) {
    public static final int DEFAULT_LIMIT = 50;
}