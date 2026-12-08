package ru.yandex.practicum.sleeptracker;

import java.util.List;

public final class MinSessionDurationAnalysis implements SleepAnalysisFunction {

    @Override
    public SleepAnalysisResult<Long> apply(List<SleepingSession> sessions) {
        long min = sessions.stream()
                .mapToLong(SleepingSession::getDurationInMinutes)
                .min()
                .orElse(0L);

        return new SleepAnalysisResult<>("Минимальная продолжительность сессии (мин)", min);
    }
}