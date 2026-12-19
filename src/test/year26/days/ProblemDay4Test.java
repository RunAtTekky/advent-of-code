package year26.days;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ProblemDay4Test {

  private final ProblemDay4 problemDay4 = new ProblemDay4();

  @Test
  public void checkPart1() {
    Long expected = 8023L;
    Long actual = (Long) problemDay4.part1();

    assertEquals(expected, actual);
  }

  @Test
  public void checkPart2() {
    Long expected = 1524L;
    Long actual = (Long) problemDay4.part2();

    assertEquals(expected, actual);
  }
}
