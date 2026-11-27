package ru.yandex.practicum.sleeptracker.analysis;

import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepSession;

import java.time.LocalDateTime;
import java.util.List;
import java.util.function.Function;

public class TotalSleeplessNights implements Function<List<SleepSession>, SleepAnalysisResult> {

    @Override
    public SleepAnalysisResult apply(List<SleepSession> sleepSessions) {

        long sleepnessNightsCount = sleepSessions
                .stream()
                .filter(TotalSleeplessNights::isSleeplessNight)
                .count();

        return new SleepAnalysisResult("Кол-во бессонных ночей", (int) sleepnessNightsCount);
    }

    public static boolean isSleeplessNight(SleepSession sleepSession) {
        if (!sleepSession.start.isBefore(sleepSession.end)) {
            return false;
        }

        LocalDateTime nightStart = sleepSession.start.toLocalDate().atStartOfDay();
        if (!sleepSession.start.isBefore(nightStart.plusHours(6))) {
            nightStart = nightStart.plusDays(1);
        }

        return sleepSession.end.isAfter(nightStart);
    }
}
