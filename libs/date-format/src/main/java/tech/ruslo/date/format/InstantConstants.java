package tech.ruslo.date.format;

import lombok.NoArgsConstructor;

import static lombok.AccessLevel.PRIVATE;

@NoArgsConstructor(access = PRIVATE)
public class InstantConstants {
    public static final String INSTANT_FORMAT = "yyyy-MM-dd'T'HH:mm:ss.SSSX";
    public static final String INSTANT_TIMEZONE = "UTC";
}