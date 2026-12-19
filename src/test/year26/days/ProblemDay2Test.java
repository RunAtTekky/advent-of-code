package year26.days;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ProblemDay2Test {

  private final ProblemDay2 problemDay2 = new ProblemDay2();

  @Test
  public void checkPart1() {
    int expected = 3544;
    int actual = (int) problemDay2.part1();

    assertEquals(expected, actual);
  }

  @Test
  public void checkPart2() {
    int expected = 5683;
    int actual = (int) problemDay2.part2();

    assertEquals(expected, actual);
  }
}
