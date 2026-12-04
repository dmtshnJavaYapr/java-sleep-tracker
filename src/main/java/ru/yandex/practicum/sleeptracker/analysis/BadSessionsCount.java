package ru.yandex.practicum.sleeptracker.analysis;

import java.util.List;
import java.util.function.Function;
import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepQuality;
import ru.yandex.practicum.sleeptracker.SleepSession;

/** Counts sessions with poor sleep quality. */
public class BadSessionsCount implements Function<List<SleepSession>, SleepAnalysisResult> {

  @Override
  public SleepAnalysisResult apply(List<SleepSession> sleepSessions) {
    List<SleepSession> badSessions =
        sleepSessions.stream()
            .filter(sleepSession -> sleepSession.quality == SleepQuality.BAD)
            .toList();

    return new SleepAnalysisResult("Кол-во сессий с плохим качество сна", badSessions.size());
  }
}
