package ru.yandex.practicum.sleeptracker.analysis;

import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepSession;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.function.Function;

public class SleepType implements Function<List<SleepSession>, SleepAnalysisResult> {

    @Override
    public SleepAnalysisResult apply(List<SleepSession> sleepSessions) {
        List<SleepSession> sessionsWithoutSleeplessAndDaySessions = sleepSessions
                .stream()
                .filter(session -> !isDaySession(session))
                .toList();

        int owlNight = (int) getTotalOwlNights(sessionsWithoutSleeplessAndDaySessions);
        int larkNight = (int) getTotalLarkNights(sessionsWithoutSleeplessAndDaySessions);
        int pigeonNight = sessionsWithoutSleeplessAndDaySessions.size() - owlNight - larkNight;

        String sleeperType = getSleeperType(owlNight, larkNight, pigeonNight);

        return new SleepAnalysisResult(sleeperType);
    }

    private long getTotalOwlNights(List<SleepSession> sleepSessions) {

        return sleepSessions
                .stream()
                .filter(this::isOwlNight)
                .count();
    }

    private boolean isOwlNight(SleepSession sleepSession) {
        LocalDate owlDateStart = sleepSession.start.toLocalDate();
        if (sleepSession.start.toLocalTime().isBefore(LocalTime.of(9, 0))) {
            owlDateStart = owlDateStart.minusDays(1);
        }
        LocalTime owlTimeStart = LocalTime.of(23, 0);
        LocalDateTime owlNightStarts = LocalDateTime.of(owlDateStart, owlTimeStart);
        LocalDateTime owlNightEnds = owlNightStarts.plusHours(10);

        return sleepSession.start.isAfter(owlNightStarts) && sleepSession.start.isBefore(owlNightEnds) &&
                sleepSession.end.isAfter(owlNightEnds);
    }


    // с жаворонками делегировал ИИ. Я правильно понимаю, что можно было с Совами поступить также...
    // ...и использовать только локальное время без даты?
    private long getTotalLarkNights(List<SleepSession> sleepSessions) {
        return sleepSessions
                .stream()
                .filter(this::isLarkNight)
                .count();
    }

    private boolean isLarkNight(SleepSession sleepSession) {
        return sleepSession.start.toLocalTime().isBefore(LocalTime.of(22, 0)) &&
                sleepSession.end.toLocalTime().isBefore(LocalTime.of(7, 0));
    }

    private boolean isDaySession(SleepSession session) {
        return session.start.toLocalDate().equals(session.end.toLocalDate())
                && !session.start.toLocalTime().isBefore(LocalTime.of(6, 0));
    }

    // возможно плохая идея из одного класса делать метод статическим
    // лучше сделать отдельный класс с одним статическим методом и использовать его метод
    // в двух?
    private boolean isSleeplessNightOrDaySession(SleepSession sleepSession) {
        return isDaySession(sleepSession) || TotalSleeplessNights.isSleeplessNight(sleepSession);
    }

    private String getSleeperType (int owlNight, int larkNight, int pigeonNight) {
        if (owlNight > larkNight && owlNight > pigeonNight)
            return "Сова";

        else if (larkNight > owlNight && larkNight > pigeonNight)
            return "Жаворонок";

        else
            return "Голубь";
        }
    }