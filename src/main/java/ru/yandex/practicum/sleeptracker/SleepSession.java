package ru.yandex.practicum.sleeptracker;

import java.time.LocalDateTime;

public class SleepSession {

    public final LocalDateTime start;
    public final LocalDateTime end;
    public final SleepQuality quality;

    public SleepSession(LocalDateTime start, LocalDateTime end, SleepQuality quality) {
        this.end = end;
        this.start = start;
        this.quality = quality;
    }
}
