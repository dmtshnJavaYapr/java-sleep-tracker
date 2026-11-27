package ru.yandex.practicum.sleeptracker;

/** Holds the result of a sleep analysis. */
public class SleepAnalysisResult {
  private String description;
  private int result;
  private String sleeperType;

  /** Creates a result for a numeric sleep metric. */
  public SleepAnalysisResult(String description, int result) {
    this.description = description;
    this.result = result;
  }

  /** Creates a result for a classified chronotype. */
  public SleepAnalysisResult(String sleeperType) {
    this.sleeperType = sleeperType;
  }

  public int getResult() {
    return result;
  }

  @Override
  public String toString() {

    if (description != null) {
      return "SleepAnalysisResult{"
          + "description='"
          + description
          + '\''
          + ", result="
          + result
          + '}';
    } else {
      return "SleepAnalysisResult{" + "sleeperType=" + sleeperType + '}';
    }
  }

  public String getSleeperType() {
    return sleeperType;
  }
}
