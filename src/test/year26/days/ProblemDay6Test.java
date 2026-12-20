package year26.days;

import org.junit.Before;
import org.junit.Test;

import java.util.Map;
import java.util.Set;

import static org.junit.Assert.assertEquals;

public class ProblemDay6Test {

  private final ProblemDay6 problemDay6 = new ProblemDay6();

  @Before
  public void setUp() {
    /*
    Using this grid
    4--9--2
    |  |  |
    1--6--5
    |  |  |
    3--8--7
    */

    problemDay6.adj.putAll(Map.ofEntries(
            Map.entry(1, Set.of(4, 6, 3)),
            Map.entry(2, Set.of(5, 9)),
            Map.entry(3, Set.of(1, 8)),
            Map.entry(4, Set.of(1, 9)),
            Map.entry(5, Set.of(7, 6, 2)),
            Map.entry(6, Set.of(9, 8, 1, 5)),
            Map.entry(7, Set.of(8, 5)),
            Map.entry(8, Set.of(7, 6, 3)),
            Map.entry(9, Set.of(6, 2, 4))
    ));

    problemDay6.findDistances(problemDay6.findCorners());
  }

  @Test
  public void checkPart1() {
    int expected = 513;
    int actual = (int) problemDay6.part1();

    assertEquals(expected, actual);
  }

  @Test
  public void checkPart2() {
    int expected = 0;
    int actual = (int) problemDay6.part2();

    assertEquals(expected, actual);
  }

  @Test
  public void cornersCheck() {
    Set<Integer> expected = Set.of(4, 2, 7, 3);
    Set<Integer> actual = problemDay6.findCorners();

    assertEquals(expected, actual);
  }

  @Test
  public void checkDistance() {
    Integer expected = 4;
    Integer actual = problemDay6.distanceMap.get(new ProblemDay6.Pair(4, 7));

    assertEquals(expected, actual);
  }

  @Test
  public void findSquareLengthTest() {
    int expected = 2;
    int actual = problemDay6.findSquareLength(problemDay6.findCorners());

    assertEquals(expected, actual);
  }

  @Test
  public void findCenterTest() {
    Integer expected = 6;
    Integer actual = problemDay6.findCenter(problemDay6.findSquareLength(problemDay6.findCorners()));

    assertEquals(expected, actual);
  }

}
