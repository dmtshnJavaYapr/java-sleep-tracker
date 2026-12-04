package ru.yandex.practicum.sleeptracker.analysis;

import java.time.LocalDateTime;
import java.util.List;
import java.util.function.Function;
import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepSession;

/** Counts sleep sessions classified as sleepless nights. */
public class TotalSleeplessNights implements Function<List<SleepSession>, SleepAnalysisResult> {

  @Override
  public SleepAnalysisResult apply(List<SleepSession> sleepSessions) {

    int sleeplessNightsCount =
            (int) sleepSessions.stream().filter(TotalSleeplessNights::isSleeplessNight).count();

    return new SleepAnalysisResult("Кол-во бессонных ночей", sleeplessNightsCount);
  }

  public static boolean isSleeplessNight(SleepSession sleepSession) {

    LocalDateTime nightStart = sleepSession.start.toLocalDate().atStartOfDay();
    if (!sleepSession.start.isBefore(nightStart.plusHours(6))) {
      nightStart = nightStart.plusDays(1);
    }

    return !sleepSession.end.isAfter(nightStart);
  }
}
