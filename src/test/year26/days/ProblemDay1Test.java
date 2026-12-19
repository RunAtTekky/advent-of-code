package year26.days;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ProblemDay1Test {

  private final ProblemDay1 problemDay1 = new ProblemDay1();

  @Test
  public void checkPart1() {
    int expected = 294403265;
    int actual = (int) problemDay1.part1();

    assertEquals(expected, actual);
  }

  @Test
  public void checkPart2() {
    int expected = 27766011;
    int actual = (int) problemDay1.part2();

    assertEquals(expected, actual);
  }
}
