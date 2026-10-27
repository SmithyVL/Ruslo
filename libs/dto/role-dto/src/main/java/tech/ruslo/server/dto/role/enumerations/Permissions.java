package tech.ruslo.server.dto.role.enumerations;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum Permissions {
    CREATE_INSTANT_INVITE(bit(0), true),
    KICK_MEMBERS(bit(1)),
    BAN_MEMBERS(bit(2)),
    ADMINISTRATOR(bit(3)),
    MANAGE_CHANNELS(bit(4)),
    MANAGE_GUILD(bit(5)),
    ADD_REACTIONS(bit(6)),
    VIEW_AUDIT_LOG(bit(7)),
    PRIORITY_SPEAKER(bit(8)),
    STREAM(bit(9), true),
    VIEW_CHANNEL(bit(10), true),
    SEND_MESSAGES(bit(11), true),
    SEND_TTS_MESSAGES(bit(12)),
    MANAGE_MESSAGES(bit(13)),
    EMBED_LINKS(bit(14)),
    ATTACH_FILES(bit(15)),
    READ_MESSAGE_HISTORY(bit(16), true),
    MENTION_EVERYONE(bit(17), true),
    USE_EXTERNAL_EMOJIS(bit(18)),
    VIEW_GUILD_INSIGHTS(bit(19)),
    CONNECT(bit(20), true),
    SPEAK(bit(21), true),
    MUTE_MEMBERS(bit(22)),
    DEAFEN_MEMBERS(bit(23)),
    MOVE_MEMBERS(bit(24)),
    USE_VAD(bit(25), true),
    CHANGE_NICKNAME(bit(26), true),
    MANAGE_NICKNAMES(bit(27)),
    MANAGE_ROLES(bit(28)),
    MANAGE_WEBHOOKS(bit(29)),
    MANAGE_GUILD_EXPRESSIONS(bit(30)),
    USE_APPLICATION_COMMANDS(bit(31)),
    REQUEST_TO_SPEAK(bit(32)),
    MANAGE_EVENTS(bit(33)),
    MANAGE_THREADS(bit(34)),
    CREATE_PUBLIC_THREADS(bit(35), true),
    CREATE_PRIVATE_THREADS(bit(36)),
    USE_EXTERNAL_STICKERS(bit(37)),
    SEND_MESSAGES_IN_THREADS(bit(38), true),
    USE_EMBEDDED_ACTIVITIES(bit(39)),
    MODERATE_MEMBERS(bit(40)),
    VIEW_CREATOR_MONETIZATION_ANALYTICS(bit(41)),
    USE_SOUNDBOARD(bit(42)),
    CREATE_GUILD_EXPRESSIONS(bit(43)),
    CREATE_EVENTS(bit(44)),
    USE_EXTERNAL_SOUNDS(bit(45)),
    SEND_VOICE_MESSAGES(bit(46)),
    SEND_POLLS(bit(49)),
    USE_EXTERNAL_APPS(bit(50));

    private final long bitMask;
    private final boolean defaultGranted;

    Permissions(long bitMask) {
        this(bitMask, false);
    }

    private static long bit(int shift) {
        return 1L << shift;
    }

    public static long defaultGrantedMask() {
        long mask = 0;
        for (var permission : values()) {
            if (permission.defaultGranted) {
                mask |= permission.bitMask;
            }
        }
        return mask;
    }

    public static long toBitMask(long[] permissionBits) {
        long mask = 0;
        for (long bit : permissionBits) {
            mask |= bit;
        }
        return mask;
    }
}
