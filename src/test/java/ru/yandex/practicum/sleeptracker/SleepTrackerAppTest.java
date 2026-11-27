package ru.yandex.practicum.sleeptracker;

import static ru.yandex.practicum.sleeptracker.SleepTrackerApp.fillSleepLog;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.analysis.AverageSessionDuration;
import ru.yandex.practicum.sleeptracker.analysis.BadSessionsCount;
import ru.yandex.practicum.sleeptracker.analysis.MaximumSessionDuration;
import ru.yandex.practicum.sleeptracker.analysis.MinimumSessionDuration;
import ru.yandex.practicum.sleeptracker.analysis.SessionsCount;
import ru.yandex.practicum.sleeptracker.analysis.SleepType;
import ru.yandex.practicum.sleeptracker.analysis.TotalSleeplessNights;

/** Tests sleep log analysis using sample sessions. */
public class SleepTrackerAppTest {

  static List<SleepSession> sleepLog;

  @BeforeAll
  static void setUp() throws IOException {
    Path path = Path.of("sleepTest.log");
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yy HH:mm");

    sleepLog = fillSleepLog(path, formatter);
  }

  @Test
  void shouldBeCountOfSessionsIsFour() {
    SessionsCount count = new SessionsCount();
    SleepAnalysisResult totalSessions = count.apply(sleepLog);
    Assertions.assertEquals(4, totalSessions.getResult());
  }

  @Test
  void shouldCountZeroSessionsForEmptyLog() {
    Assertions.assertEquals(0, new SessionsCount().apply(List.of()).getResult());
  }

  @Test
  void shouldFindShortestSessionInMinutes() {
    Assertions.assertEquals(50, new MinimumSessionDuration().apply(sleepLog).getResult());
  }

  @Test
  void shouldReturnZeroMinimumDurationForEmptyLog() {
    Assertions.assertEquals(0, new MinimumSessionDuration().apply(List.of()).getResult());
  }

  @Test
  void shouldFindLongestSessionInMinutes() {
    Assertions.assertEquals(585, new MaximumSessionDuration().apply(sleepLog).getResult());
  }

  @Test
  void shouldReturnZeroMaximumDurationForEmptyLog() {
    Assertions.assertEquals(0, new MaximumSessionDuration().apply(List.of()).getResult());
  }

  @Test
  void shouldTruncateAverageDurationToWholeMinutes() {
    List<SleepSession> sessions = List.of(sleepLog.get(0), sleepLog.get(2));

    Assertions.assertEquals(317, new AverageSessionDuration().apply(sessions).getResult());
  }

  @Test
  void shouldReturnZeroAverageDurationForEmptyLog() {
    Assertions.assertEquals(0, new AverageSessionDuration().apply(List.of()).getResult());
  }

  @Test
  void shouldCountOnlyBadSessionsInMixedLog() {
    Assertions.assertEquals(1, new BadSessionsCount().apply(sleepLog).getResult());
  }

  @Test
  void shouldCountZeroBadSessionsWhenAllSessionsAreGoodOrNormal() {
    List<SleepSession> sessions =
        sleepLog.stream().filter(session -> session.quality != SleepQuality.BAD).toList();

    Assertions.assertEquals(0, new BadSessionsCount().apply(sessions).getResult());
  }

  @Test
  void shouldBeNotEmptyLog() {
    Assertions.assertFalse(sleepLog.isEmpty());
  }

  @Test
  void countsOverlapAfterMidnight() {
    Assertions.assertEquals(1, countNightOverlaps("2026-10-13T23:00", "2026-10-14T02:00"));
  }

  @Test
  void countsOverlapBeforeSixOnTheSameDay() {
    Assertions.assertEquals(1, countNightOverlaps("2026-10-14T05:00", "2026-10-14T07:00"));
  }

  @Test
  void excludesSessionsThatOnlyTouchTheNightWindow() {
    Assertions.assertEquals(0, countNightOverlaps("2026-10-13T23:00", "2026-10-14T00:00"));
    Assertions.assertEquals(0, countNightOverlaps("2026-10-14T06:00", "2026-10-14T07:00"));
  }

  @Test
  void excludesSessionsWithoutPositiveDuration() {
    Assertions.assertEquals(0, countNightOverlaps("2026-10-14T02:00", "2026-10-14T02:00"));
    Assertions.assertEquals(0, countNightOverlaps("2026-10-14T03:00", "2026-10-14T02:00"));
  }

  // этот метод предложила сделать ИИшка, чтобы проще было проводить тесты. Последние два теста тоже
  // дело рук ИИ
  // Пока тесты, самое бесячее. Когда дело доходит до несколько однообразных штук, делегирую чатику
  private int countNightOverlaps(String start, String end) {
    SleepSession session =
        new SleepSession(LocalDateTime.parse(start), LocalDateTime.parse(end), SleepQuality.NORMAL);
    return new TotalSleeplessNights().apply(List.of(session)).getResult();
  }

  @Test
  void shouldBePigeonByTestLog() {

    SleepAnalysisResult sleeperType = new SleepType().apply(sleepLog);
    Assertions.assertEquals("Голубь", sleeperType.getSleeperType());
  }

  @Test
  void shouldBePigeonIfOnlyDaySessions() throws IOException {
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yy HH:mm");
    List<SleepSession> sessions = fillSleepLog(Path.of("sleepTest-day.log"), formatter);
    SleepAnalysisResult sleeperType = new SleepType().apply(sessions);
    Assertions.assertEquals("Голубь", sleeperType.getSleeperType());
  }

  @Test
  void shouldBeLarkIfMostSessionsBeLarkNights() throws IOException {
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yy HH:mm");
    List<SleepSession> sessions = fillSleepLog(Path.of("sleepTest-lark.log"), formatter);
    SleepAnalysisResult sleeperType = new SleepType().apply(sessions);
    Assertions.assertEquals("Жаворонок", sleeperType.getSleeperType());
  }

  @Test
  void shouldBeOwlIfMostSessionsBeOwlNights() throws IOException {
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yy HH:mm");
    List<SleepSession> sessions = fillSleepLog(Path.of("sleepTest-owl.log"), formatter);
    SleepAnalysisResult sleeperType = new SleepType().apply(sessions);
    Assertions.assertEquals("Сова", sleeperType.getSleeperType());
  }
}
