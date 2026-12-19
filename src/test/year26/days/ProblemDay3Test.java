package year26.days;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ProblemDay3Test {

  private final ProblemDay3 problemDay3 = new ProblemDay3();

  @Test
  public void checkPart1() {
    int expected = 316;
    int actual = (int) problemDay3.part1();

    assertEquals(expected, actual);
  }

  @Test
  public void checkPart2() {
    int expected = 1273;
    int actual = (int) problemDay3.part2();

    assertEquals(expected, actual);
  }
}
