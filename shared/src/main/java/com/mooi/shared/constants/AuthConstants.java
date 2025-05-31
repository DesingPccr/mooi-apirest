package com.mooi.shared.constants;

import java.time.Duration;

public class AuthConstants {
    public static final String API_SECRET_KEY = "fcbad4229ec660a94614dd9a1fa94ec7868c699fa8a521352712e5262b9fbe13";

    public static final int ACCESS_WEB_TOKEN_EXPIRATION_HOURS = 2;
    public static final long ACCESS_APP_TOKEN_EXPIRATION = Duration.ofHours(2).toMillis(); // 2 horas
    public static final int REFRESH_WEB_TOKEN_EXPIRATION_DAYS = 7;
    public static final long REFRESH_APP_TOKEN_EXPIRATION = Duration.ofDays(30).toMillis();
}
