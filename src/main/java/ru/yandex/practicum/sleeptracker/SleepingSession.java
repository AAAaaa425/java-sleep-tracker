package ru.yandex.practicum.sleeptracker;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Objects;

public final class SleepingSession {

    private final LocalDateTime sleepStart;
    private final LocalDateTime wakeUp;
    private final SleepQuality quality;

    public SleepingSession(LocalDateTime sleepStart, LocalDateTime wakeUp, SleepQuality quality) {
        this.sleepStart = Objects.requireNonNull(sleepStart);
        this.wakeUp = Objects.requireNonNull(wakeUp);
        this.quality = Objects.requireNonNull(quality);

        if (!wakeUp.isAfter(sleepStart)) {
            throw new IllegalArgumentException("Время пробуждения должно быть позже времени засыпания.");
        }
    }

    public LocalDateTime getSleepStart() {
        return sleepStart;
    }

    public LocalDateTime getWakeUp() {
        return wakeUp;
    }

    public SleepQuality getQuality() {
        return quality;
    }

    public long getDurationInMinutes() {
        return Duration.between(sleepStart, wakeUp).toMinutes();
    }
}