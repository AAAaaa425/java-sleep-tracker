package ru.yandex.practicum.sleeptracker;

import java.util.Locale;

public enum SleepQuality {
    GOOD,
    NORMAL,
    BAD;

    public static SleepQuality fromString(String value) {
        return SleepQuality.valueOf(value.trim().toUpperCase(Locale.ROOT));
    }
}