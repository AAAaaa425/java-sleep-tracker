package ru.yandex.practicum.sleeptracker;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.LongStream;

public final class SleeplessNightsAnalysis implements SleepAnalysisFunction {

    private static final LocalTime NOON = LocalTime.NOON;

    @Override
    public SleepAnalysisResult<Long> apply(List<SleepingSession> sessions) {
        if (sessions.isEmpty()) {
            return new SleepAnalysisResult<>("Количество бессонных ночей", 0L);
        }

        SleepingSession firstSession = sessions.get(0);
        SleepingSession lastSession = sessions.get(sessions.size() - 1);

        LocalDate firstNight = firstSession.getSleepStart().toLocalDate();

        if (firstSession.getSleepStart().toLocalTime().isAfter(NOON)) {
            firstNight = firstNight.plusDays(1);
        }

        LocalDate endExclusive = lastSession.getWakeUp().toLocalDate().plusDays(1);

        long possibleNights = ChronoUnit.DAYS.between(firstNight, endExclusive);

        if (possibleNights <= 0) {
            return new SleepAnalysisResult<>("Количество бессонных ночей", 0L);
        }

        long nightsWithSleep = LongStream.range(0, possibleNights).mapToObj(firstNight::plusDays).filter(nightDate
                -> sessions.stream().anyMatch(session -> NightUtils.overlapsNight(session, nightDate))).count();

        return new SleepAnalysisResult<>("Количество бессонных ночей", possibleNights - nightsWithSleep);
    }
}