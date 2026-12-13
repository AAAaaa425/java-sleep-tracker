package ru.yandex.practicum.sleeptracker;

import java.time.LocalTime;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public final class ChronotypeAnalysis implements SleepAnalysisFunction {

    private static final LocalTime LATE_BEDTIME = LocalTime.of(23, 0);
    private static final LocalTime EARLY_BEDTIME = LocalTime.of(22, 0);
    private static final LocalTime EARLY_WAKE_UP = LocalTime.of(7, 0);
    private static final LocalTime LATE_WAKE_UP = LocalTime.of(9, 0);

    @Override
    public SleepAnalysisResult<Chronotype> apply(List<SleepingSession> sessions) {

        Map<Chronotype, Long> counts = sessions.stream().filter(NightUtils::isNightSession).map(this::classify)
                .collect(Collectors.groupingBy(chronotype
                -> chronotype, () -> new EnumMap<>(Chronotype.class), Collectors.counting()));

        long owls = counts.getOrDefault(Chronotype.OWL, 0L);
        long larks = counts.getOrDefault(Chronotype.LARK, 0L);
        long pigeons = counts.getOrDefault(Chronotype.PIGEON, 0L);

        Chronotype result = owls > larks && owls > pigeons ? Chronotype.OWL : larks > owls && larks > pigeons ? Chronotype.LARK : Chronotype.PIGEON;

        return new SleepAnalysisResult<>("Хронотип пользователя", result);
    }

    private Chronotype classify(SleepingSession session) {

        LocalTime bedtime = session.getSleepStart().toLocalTime();
        LocalTime wakeUp = session.getWakeUp().toLocalTime();

        if (bedtime.isAfter(LATE_BEDTIME) && wakeUp.isAfter(LATE_WAKE_UP)) {
            return Chronotype.OWL;
        }

        if (bedtime.isBefore(EARLY_BEDTIME) && wakeUp.isBefore(EARLY_WAKE_UP)) {
            return Chronotype.LARK;
        }

        return Chronotype.PIGEON;
    }
}