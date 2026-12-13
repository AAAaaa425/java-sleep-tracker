package ru.yandex.practicum.sleeptracker;

import java.util.List;

public final class MaxSessionDurationAnalysis implements SleepAnalysisFunction {

    @Override
    public SleepAnalysisResult<Long> apply(List<SleepingSession> sessions) {
        long max = sessions.stream()
                .mapToLong(SleepingSession::getDurationInMinutes)
                .max()
                .orElse(0L);

        return new SleepAnalysisResult<>("Максимальная продолжительность сессии (мин)", max);
    }
}