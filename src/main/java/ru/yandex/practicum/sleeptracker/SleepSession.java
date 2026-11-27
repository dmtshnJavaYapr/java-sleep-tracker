package ru.yandex.practicum.sleeptracker;

import java.time.LocalDateTime;

/** Represents a sleep session and its recorded quality. */
public class SleepSession {

  public final LocalDateTime start;
  public final LocalDateTime end;
  public final SleepQuality quality;

  /** Creates a sleep session with its start, end, and recorded quality. */
  public SleepSession(LocalDateTime start, LocalDateTime end, SleepQuality quality) {
    this.end = end;
    this.start = start;
    this.quality = quality;
  }
}
