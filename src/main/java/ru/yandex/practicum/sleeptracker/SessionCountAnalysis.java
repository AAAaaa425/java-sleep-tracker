package ru.yandex.practicum.sleeptracker;

import java.util.List;

public final class SessionCountAnalysis implements SleepAnalysisFunction {

    @Override
    public SleepAnalysisResult<Long> apply(List<SleepingSession> sessions) {
        long count = sessions.stream().count();

        return new SleepAnalysisResult<>("Всего сессий сна", count);
    }
}
