package ru.yandex.practicum.sleeptracker;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.stream.LongStream;

final class NightUtils {

    static final LocalTime NIGHT_END = LocalTime.of(6, 0);

    private NightUtils() {
    }

    static boolean overlapsNight(SleepingSession session, LocalDate nightDate) {
        LocalDateTime nightStart = nightDate.atStartOfDay();

        LocalDateTime nightEnd = nightDate.atTime(NIGHT_END);

        return session.getSleepStart().isBefore(nightEnd) && session.getWakeUp().isAfter(nightStart);
    }

    static boolean isNightSession(SleepingSession session) {

        LocalDate firstDate = session.getSleepStart().toLocalDate();

        LocalDate lastDate = session.getWakeUp().toLocalDate();

        long numberOfDates = ChronoUnit.DAYS.between(firstDate, lastDate) + 1;

        return LongStream.range(0, numberOfDates)
                .mapToObj(firstDate::plusDays)
                .anyMatch(date -> overlapsNight(session, date));
    }
}