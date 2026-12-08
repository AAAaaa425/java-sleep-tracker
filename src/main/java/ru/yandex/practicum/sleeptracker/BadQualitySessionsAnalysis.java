package ru.yandex.practicum.sleeptracker;

import java.util.List;

public final class BadQualitySessionsAnalysis implements SleepAnalysisFunction {

    @Override
    public SleepAnalysisResult<Long> apply(List<SleepingSession> sessions) {
        long count = sessions.stream().filter(session -> session.getQuality() == SleepQuality.BAD).count();

        return new SleepAnalysisResult<>("Количество сессий с плохим качеством сна", count
        );
    }
}