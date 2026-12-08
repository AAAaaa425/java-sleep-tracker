package ru.yandex.practicum.sleeptracker;

import java.util.Objects;

public final class SleepAnalysisResult<T> {

    private final String description;
    private final T value;

    public SleepAnalysisResult(String description, T value) {

        if (description == null) {
            throw new IllegalArgumentException("Описание не должно быть null.");
        }

        if (value == null) {
            throw new IllegalArgumentException("Результат не должен быть null.");
        }

        this.description = description;
        this.value = value;
    }

    public String getDescription() {
        return description;
    }

    public T getValue() {
        return value;
    }
}