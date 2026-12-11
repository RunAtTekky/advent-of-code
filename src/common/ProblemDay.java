package common;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public abstract class ProblemDay {
  protected int day;
  protected int year;

  public ProblemDay(int day, int year) {
    this.day = day;
    this.year = year;
  }

  public static File getResource(String path) {
    return new File("src/resources/" + path);
  }

  public static String getResourceAsString(String path) {
    try {
      return Files.readString(getResource(path).toPath());
    } catch (IOException e) {
      throw new IllegalStateException(e);
    }
  }

  private String getDayPath() {
    return year + "/" + day + ".txt";
  }

  protected String takeInput() {
    return getResourceAsString(getDayPath());
  }

  private Object solutionPart1;
  private Object solutionPart2;

  protected abstract Object part1();

  protected abstract Object part2();

  public void printAnswer() {
    System.out.println("Printing answers for " + year + "-day" + day);
    System.out.println("Part 1: " + part1());
    System.out.println("Part 2: " + part2());
    System.out.println();
  }

}
