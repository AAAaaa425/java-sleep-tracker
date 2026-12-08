package ru.yandex.practicum.sleeptracker;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

public final class SleepLogReader {

    private static final DateTimeFormatter DATE_TIME_FORMATTER =
            DateTimeFormatter.ofPattern("dd.MM.yy HH:mm");

    public List<SleepingSession> readResource(String resourceName)
            throws IOException {

        InputStream inputStream =
                SleepLogReader.class.getResourceAsStream(resourceName);

        if (inputStream == null) {
            throw new IOException(
                    "Файл не найден: " + resourceName
            );
        }

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(
                        inputStream,
                        StandardCharsets.UTF_8
                )
        )) {
            return reader.lines()
                    .filter(line -> !line.isBlank())
                    .map(this::parseLine)
                    .collect(Collectors.toUnmodifiableList());
        }
    }

    private SleepingSession parseLine(String line) {

        String[] parts = line.split(";", -1);

        if (parts.length != 3) {
            throw new IllegalArgumentException(
                    "Некорректная запись в логе: " + line
            );
        }

        try {
            LocalDateTime sleepStart =
                    LocalDateTime.parse(
                            parts[0].trim(),
                            DATE_TIME_FORMATTER
                    );

            LocalDateTime wakeUp =
                    LocalDateTime.parse(
                            parts[1].trim(),
                            DATE_TIME_FORMATTER
                    );

            SleepQuality quality =
                    SleepQuality.fromString(parts[2]);

            return new SleepingSession(
                    sleepStart,
                    wakeUp,
                    quality
            );

        } catch (RuntimeException exception) {
            throw new IllegalArgumentException(
                    "Не удалось прочитать запись: " + line,
                    exception
            );
        }
    }
}