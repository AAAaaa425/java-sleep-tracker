package ru.yandex.practicum.sleeptracker;

import java.util.List;

public final class AverageSessionDurationAnalysis implements SleepAnalysisFunction {

    @Override
    public SleepAnalysisResult<Double> apply(List<SleepingSession> sessions) {
        double average = sessions.stream()
                .mapToLong(SleepingSession::getDurationInMinutes)
                .average()
                .orElse(0.0);

        return new SleepAnalysisResult<>("Средняя продолжительность сессии (мин)", average);
    }
}