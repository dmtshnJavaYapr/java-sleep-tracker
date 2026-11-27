package ru.yandex.practicum.sleeptracker;

public class SleepAnalysisResult {
    private String description;
    private int result;
    private String sleeperType;

    public SleepAnalysisResult(String description, int result) {
        this.description = description;
        this.result = result;
    }

    public SleepAnalysisResult(String sleeperType) {
        this.sleeperType = sleeperType;
    }

    public int getResult() {
        return result;
    }

    @Override
    public String toString() {

        if (description != null) {
            return "SleepAnalysisResult{" +
                    "description='" + description + '\'' +
                    ", result=" + result +
                    '}';
        }

        else {
            return "SleepAnalysisResult{" +
                    "sleeperType=" + sleeperType +'}';
        }
    }

    public String getSleeperType() {
        return sleeperType;
    }
}
