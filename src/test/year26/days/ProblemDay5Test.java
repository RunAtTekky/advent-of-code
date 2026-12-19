package year26.days;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ProblemDay5Test {

  private final ProblemDay5 problemDay5 = new ProblemDay5();

  @Test
  public void checkPart1() {
    Long expected = 21665L;
    Long actual = (Long) problemDay5.part1();

    assertEquals(expected, actual);
  }

  @Test
  public void checkPart2() {
    Long expected = 40020712L;
    Long actual = (Long) problemDay5.part2();

    assertEquals(expected, actual);
  }
}
