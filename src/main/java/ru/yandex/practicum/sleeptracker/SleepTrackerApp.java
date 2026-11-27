package ru.yandex.practicum.sleeptracker;

import ru.yandex.practicum.sleeptracker.analysis.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Stream;

public class SleepTrackerApp {

    static List<Function<List<SleepSession>, SleepAnalysisResult>> functions = List.of(
            new SessionsCount(),
            new MinimumSessionDuration(),
            new MaximumSessionDuration(),
            new AverageSessionDuration(),
            new BadSessionsCount(),
            new SleepType()
    );

    public static void main(String[] args) {
        try {
            Path path;
            try {
                path = Path.of(args[0]);
            }

            catch (ArrayIndexOutOfBoundsException e) {
                System.err.println("args пуст. Используем лог по умолчанию");
                path = Path.of("sleep.log");
            }

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yy HH:mm");
            List<SleepSession> sleepLog = fillSleepLog(path, formatter);

            functions
                    .stream()
                    .forEach(function -> System.out.println(
                            function.apply(sleepLog)
                    ));

        }

        catch (IndexOutOfBoundsException | IOException e) {
            System.out.println(e.getMessage());

            }
    }

    public static List<SleepSession> fillSleepLog(Path path, DateTimeFormatter formatter) throws IOException {
        try (Stream<String> lines = Files.lines(path)) {
            List<SleepSession> sleepLog = lines.map(line -> {
                String[] parts = line.split(";");

                LocalDateTime start = LocalDateTime.parse(parts[0], formatter);
                LocalDateTime end = LocalDateTime.parse(parts[1], formatter);
                SleepQuality sleepQuality = SleepQuality.valueOf(parts[2].trim());
                return new SleepSession(start, end, sleepQuality);
            }).toList();

            return sleepLog;
        }
    }
}
