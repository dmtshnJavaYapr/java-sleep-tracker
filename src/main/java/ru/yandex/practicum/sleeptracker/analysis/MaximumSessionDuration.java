package ru.yandex.practicum.sleeptracker.analysis;

import java.time.Duration;
import java.util.List;
import java.util.function.Function;
import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepSession;

/** Finds the longest sleep session. */
public class MaximumSessionDuration implements Function<List<SleepSession>, SleepAnalysisResult> {

  @Override
  public SleepAnalysisResult apply(List<SleepSession> sleepSessions) {
    int maxSession =
        sleepSessions.stream()
            .mapToInt(session -> (int) Duration.between(session.start, session.end).toMinutes())
            .max()
            .orElse(0);

    return new SleepAnalysisResult("Максимальная сессия", maxSession);
  }
}
