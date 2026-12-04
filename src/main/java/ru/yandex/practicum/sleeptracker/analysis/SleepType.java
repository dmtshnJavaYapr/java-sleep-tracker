package ru.yandex.practicum.sleeptracker.analysis;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.function.Function;
import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepSession;

/** Determines the dominant chronotype from sleep sessions. */
public class SleepType implements Function<List<SleepSession>, SleepAnalysisResult> {
  private static final String LARK = "Жаворонок";
  private static final String OWL = "Сова";
  private static final String PIGEON = "Голубь";

  @Override
  public SleepAnalysisResult apply(List<SleepSession> sleepSessions) {


    List<SleepSession> sessionsWithoutSleeplessAndDaySessions =
        sleepSessions.stream().filter(session -> !isSleeplessNightOrDaySession(session)).toList();

    int owlNight = getTotalOwlNights(sessionsWithoutSleeplessAndDaySessions);
    int larkNight = getTotalLarkNights(sessionsWithoutSleeplessAndDaySessions);
    int pigeonNight = sessionsWithoutSleeplessAndDaySessions.size() - owlNight - larkNight;

    String sleeperType = getSleeperType(owlNight, larkNight, pigeonNight);

    return new SleepAnalysisResult(sleeperType);
  }

  private int getTotalOwlNights(List<SleepSession> sleepSessions) {

    return (int) sleepSessions.stream().filter(this::isOwlNight).count();
  }

  private boolean isOwlNight(SleepSession sleepSession) {
    LocalDate owlDateStart = sleepSession.start.toLocalDate();
    if (sleepSession.start.toLocalTime().isBefore(LocalTime.of(9, 0))) {
      owlDateStart = owlDateStart.minusDays(1);
    }
    LocalTime owlTimeStart = LocalTime.of(23, 0);
    LocalDateTime owlNightStarts = LocalDateTime.of(owlDateStart, owlTimeStart);
    LocalDateTime owlNightEnds = owlNightStarts.plusHours(10);

    return sleepSession.start.isAfter(owlNightStarts)
        && sleepSession.start.isBefore(owlNightEnds)
        && sleepSession.end.isAfter(owlNightEnds);
  }

  private int getTotalLarkNights(List<SleepSession> sleepSessions) {
    return (int) sleepSessions.stream().filter(this::isLarkNight).count();
  }

  private boolean isLarkNight(SleepSession sleepSession) {
    return !sleepSession.start.toLocalDate().equals(sleepSession.end.toLocalDate())
            && sleepSession.start.toLocalTime().isBefore(LocalTime.of(22, 0))
        && sleepSession.end.toLocalTime().isBefore(LocalTime.of(7, 0));
  }

  private boolean isDaySession(SleepSession session) {
    LocalTime nightEndsTime6AM = LocalTime.of(6, 0);
    return session.start.toLocalDate().equals(session.end.toLocalDate())
        && session.start.toLocalTime().isAfter(nightEndsTime6AM);
  }

  private boolean isSleeplessNightOrDaySession(SleepSession sleepSession) {
    return isDaySession(sleepSession) || TotalSleeplessNights.isSleeplessNight(sleepSession);
  }

  private String getSleeperType(int owlNight, int larkNight, int pigeonNight) {
    if (owlNight > larkNight && owlNight > pigeonNight) {
      return OWL;
    } else if (larkNight > owlNight && larkNight > pigeonNight) {
      return LARK;
    } else {
      return PIGEON;
    }
  }
}
