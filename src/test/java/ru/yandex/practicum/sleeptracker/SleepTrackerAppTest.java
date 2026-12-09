package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

class SleepTrackerAppTest {

    @Test
    void countsAllSessions() {
        List<SleepingSession> sessions = List.of(
                session("2025-10-01T23:00", "2025-10-02T07:00", SleepQuality.GOOD),
                session("2025-10-02T14:00", "2025-10-02T15:00", SleepQuality.NORMAL));

        assertEquals(2L, new SessionCountAnalysis().apply(sessions).getValue().longValue());
    }

    @Test
    void returnsZeroWhenThereAreNoSessions() {
        assertEquals(0L, new SessionCountAnalysis().apply(List.of()).getValue().longValue());
    }

    @Test
    void findsMinimumDuration() {
        List<SleepingSession> sessions = List.of(
                session("2025-10-01T22:00", "2025-10-01T23:30", SleepQuality.GOOD),
                session("2025-10-02T00:30", "2025-10-02T03:30", SleepQuality.NORMAL));

        assertEquals(90L, new MinSessionDurationAnalysis().apply(sessions).getValue().longValue());
    }

    @Test
    void minimumDurationCanBeTheOnlySession() {
        List<SleepingSession> sessions = List.of(session("2025-10-01T01:00", "2025-10-01T02:05", SleepQuality.GOOD));

        assertEquals(65L, new MinSessionDurationAnalysis().apply(sessions).getValue().longValue());
    }

    @Test
    void findsMaximumDuration() {
        List<SleepingSession> sessions = List.of(
                session("2025-10-01T22:00", "2025-10-01T23:30", SleepQuality.GOOD),
                session("2025-10-02T00:30", "2025-10-02T03:30", SleepQuality.NORMAL));

        assertEquals(180L, new MaxSessionDurationAnalysis().apply(sessions).getValue().longValue());
    }

    @Test
    void maximumDurationCanBeTheOnlySession() {
        List<SleepingSession> sessions = List.of(session("2025-10-01T01:00", "2025-10-01T02:05", SleepQuality.GOOD));

        assertEquals(65L, new MaxSessionDurationAnalysis().apply(sessions).getValue().longValue());
    }

    @Test
    void calculatesAverageDuration() {
        List<SleepingSession> sessions = List.of(
                session("2025-10-01T22:00", "2025-10-01T23:00", SleepQuality.GOOD),
                session("2025-10-02T00:30", "2025-10-02T02:30", SleepQuality.NORMAL),
                session("2025-10-03T00:30", "2025-10-03T04:30", SleepQuality.BAD));

        assertEquals(140.0, new AverageSessionDurationAnalysis().apply(sessions).getValue().doubleValue());
    }

    @Test
    void averageDurationOfOneSessionEqualsItsDuration() {
        List<SleepingSession> sessions = List.of(session("2025-10-01T01:00", "2025-10-01T02:35", SleepQuality.GOOD));

        assertEquals(95.0, new AverageSessionDurationAnalysis().apply(sessions).getValue().doubleValue());
    }

    @Test
    void countsOnlyBadQualitySessions() {
        List<SleepingSession> sessions = List.of(
                session("2025-10-01T22:00", "2025-10-02T07:00", SleepQuality.BAD),
                session("2025-10-02T22:00", "2025-10-03T07:00", SleepQuality.GOOD),
                session("2025-10-03T22:00", "2025-10-04T07:00", SleepQuality.BAD));

        assertEquals(2L, new BadQualitySessionsAnalysis().apply(sessions).getValue().longValue());
    }

    @Test
    void badQualityCountIsZeroWhenAllSessionsAreGoodOrNormal() {
        List<SleepingSession> sessions = List.of(
                session("2025-10-01T22:00", "2025-10-02T07:00", SleepQuality.GOOD),
                session("2025-10-02T22:00", "2025-10-03T07:00", SleepQuality.NORMAL));

        assertEquals(0L, new BadQualitySessionsAnalysis().apply(sessions).getValue().longValue());
    }

    @Test
    void doesNotCountAnOvernightSessionAsSleeplessNight() {
        List<SleepingSession> sessions = List.of(session("2025-10-01T23:00", "2025-10-02T07:00", SleepQuality.GOOD));

        assertEquals(0L, new SleeplessNightsAnalysis().apply(sessions).getValue().longValue());
    }

    @Test
    void countsNightWithoutAnySleep() {
        List<SleepingSession> sessions = List.of(
                session("2025-10-01T13:00", "2025-10-01T14:00", SleepQuality.NORMAL),
                session("2025-10-02T14:00", "2025-10-02T15:00", SleepQuality.NORMAL));

        assertEquals(1L, new SleeplessNightsAnalysis().apply(sessions).getValue().longValue());
    }

    @Test
    void sleepStartingAfterMidnightCountsForThatNight() {
        List<SleepingSession> sessions = List.of(session("2025-10-01T00:10", "2025-10-01T06:20", SleepQuality.GOOD));

        assertEquals(0L, new SleeplessNightsAnalysis().apply(sessions).getValue().longValue());
    }

    @Test
    void sessionStartingExactlyAtSixDoesNotCountAsNightSleep() {
        List<SleepingSession> sessions = List.of(session("2025-10-01T06:00", "2025-10-01T08:00", SleepQuality.GOOD));

        assertEquals(1L, new SleeplessNightsAnalysis().apply(sessions).getValue().longValue());
    }

    @Test
    void countsSleeplessNightsAcrossMonthBoundary() {
        List<SleepingSession> sessions = List.of(
                session("2025-01-31T23:00", "2025-02-01T08:00", SleepQuality.GOOD),
                session("2025-03-01T13:00", "2025-03-01T14:00", SleepQuality.NORMAL));

        assertEquals(28L, new SleeplessNightsAnalysis().apply(sessions).getValue().longValue());
    }

    @Test
    void firstSessionBeforeNoonMakesItsDateTheFirstPotentialNight() {
        List<SleepingSession> sessions = List.of(
                session("2025-10-01T07:00", "2025-10-01T08:00", SleepQuality.NORMAL),
                session("2025-10-01T14:00", "2025-10-01T15:00", SleepQuality.NORMAL));

        assertEquals(1L, new SleeplessNightsAnalysis().apply(sessions).getValue().longValue());
    }

    @Test
    void emptyLogHasNoSleeplessNights() {
        assertEquals(0L, new SleeplessNightsAnalysis().apply(List.of()).getValue().longValue());
    }

    @Test
    void classifiesOwl() {
        List<SleepingSession> sessions = List.of(session("2025-10-01T23:30", "2025-10-02T10:00", SleepQuality.GOOD));

        assertEquals(Chronotype.OWL, new ChronotypeAnalysis().apply(sessions).getValue());
    }

    @Test
    void classifiesLark() {
        List<SleepingSession> sessions = List.of(session("2025-10-01T21:30", "2025-10-02T06:30", SleepQuality.GOOD));

        assertEquals(Chronotype.LARK, new ChronotypeAnalysis().apply(sessions).getValue());
    }

    @Test
    void choosesChronotypeThatOccursMostOften() {
        List<SleepingSession> sessions = List.of(
                session("2025-10-01T23:30", "2025-10-02T10:00", SleepQuality.GOOD),
                session("2025-10-02T23:40", "2025-10-03T10:10", SleepQuality.GOOD),
                session("2025-10-03T21:30", "2025-10-04T06:30", SleepQuality.GOOD));

        assertEquals(Chronotype.OWL, new ChronotypeAnalysis().apply(sessions).getValue());
    }

    @Test
    void tieBetweenChronotypesIsClassifiedAsPigeon() {
        List<SleepingSession> sessions = List.of(
                session("2025-10-01T23:30", "2025-10-02T10:00", SleepQuality.GOOD),
                session("2025-10-02T21:30", "2025-10-03T06:30", SleepQuality.GOOD));

        assertEquals(Chronotype.PIGEON, new ChronotypeAnalysis().apply(sessions).getValue());
    }

    @Test
    void ignoresDaytimeSessionsWhenChoosingChronotype() {
        List<SleepingSession> sessions = List.of(
                session("2025-10-01T23:30", "2025-10-02T10:00", SleepQuality.GOOD),
                session("2025-10-02T13:00", "2025-10-02T14:00", SleepQuality.NORMAL),
                session("2025-10-03T14:00", "2025-10-03T15:00", SleepQuality.NORMAL));

        assertEquals(Chronotype.OWL, new ChronotypeAnalysis().apply(sessions).getValue());
    }

    @Test
    void noNightSessionsMeansPigeon() {
        List<SleepingSession> sessions = List.of(session("2025-10-01T13:00", "2025-10-01T14:00", SleepQuality.NORMAL));

        assertEquals(Chronotype.PIGEON, new ChronotypeAnalysis().apply(sessions).getValue());
    }

    private SleepingSession session(String start, String end, SleepQuality quality) {
        return new SleepingSession(LocalDateTime.parse(start), LocalDateTime.parse(end), quality);
    }
}