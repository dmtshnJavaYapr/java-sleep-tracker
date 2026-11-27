package ru.yandex.practicum.sleeptracker.analysis;

import java.time.Duration;
import java.util.List;
import java.util.OptionalDouble;
import java.util.function.Function;
import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepSession;

/** Calculates the average sleep session duration. */
public class AverageSessionDuration implements Function<List<SleepSession>, SleepAnalysisResult> {

  @Override
  public SleepAnalysisResult apply(List<SleepSession> sleepSessions) {
    OptionalDouble avgSession =
        sleepSessions.stream()
            .mapToInt(session -> (int) Duration.between(session.start, session.end).toMinutes())
            .average();

    int average = avgSession.isPresent() ? (int) avgSession.getAsDouble() : 0;

    return new SleepAnalysisResult("Средняя длительность сессии", average);
  }
}
