package ru.yandex.practicum.sleeptracker;

import java.io.IOException;
import java.util.List;

public class SleepTrackerApp {

    private static final String LOG_FILE = "/sleep_log.txt";

    private static final List<SleepAnalysisFunction> ANALYSIS_FUNCTIONS =
            List.of(
                    new SessionCountAnalysis(),
                    new MinSessionDurationAnalysis(),
                    new MaxSessionDurationAnalysis(),
                    new AverageSessionDurationAnalysis(),
                    new BadQualitySessionsAnalysis(),
                    new SleeplessNightsAnalysis(),
                    new ChronotypeAnalysis()
            );

    public static void main(String[] args) {

        try {
            List<SleepingSession> sessions =
                    new SleepLogReader().readResource(LOG_FILE);

            ANALYSIS_FUNCTIONS.stream()
                    .map(function -> function.apply(sessions))
                    .forEach(result ->
                            System.out.println(
                                    result.getDescription()
                                            + ": "
                                            + result.getValue()
                            )
                    );

        } catch (IOException | RuntimeException exception) {
            System.out.println(
                    "Не удалось обработать лог сна: "
                            + exception.getMessage()
            );
        }
    }
}