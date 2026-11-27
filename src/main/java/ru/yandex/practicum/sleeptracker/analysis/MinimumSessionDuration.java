package ru.yandex.practicum.sleeptracker.analysis;

import ru.yandex.practicum.sleeptracker.SleepAnalysisResult;
import ru.yandex.practicum.sleeptracker.SleepSession;

import java.time.Duration;
import java.util.List;
import java.util.function.Function;

public class MinimumSessionDuration implements Function<List<SleepSession>, SleepAnalysisResult> {

    @Override
    public SleepAnalysisResult apply(List<SleepSession> sleepSessions) {
        int minSession = sleepSessions
                .stream()
                .mapToInt(session -> (int) Duration.between(session.start, session.end).toMinutes())
                .min()
                .orElse(0);

        return new SleepAnalysisResult("Минимальная сессия", minSession);
    }
}
