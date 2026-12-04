package ru.yandex.practicum.sleeptracker.analysis;

import java.util.List;
import java.util.function.Function;
import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepSession;

/** Counts the recorded sleep sessions. */
public class SessionsCount implements Function<List<SleepSession>, SleepAnalysisResult> {

  @Override
  public SleepAnalysisResult apply(List<SleepSession> sleepSessions) {
    return new SleepAnalysisResult("Всего сессий", sleepSessions.size());
  }
}
