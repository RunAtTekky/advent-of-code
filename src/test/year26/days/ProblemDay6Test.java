package year26.days;

import org.junit.Before;
import org.junit.Test;

import java.awt.*;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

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
    List<ProblemDay6.Pair> expected = List.of(new ProblemDay6.Pair(45, 36));
    List<ProblemDay6.Pair> actual = (List<ProblemDay6.Pair>) problemDay6.part2();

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

  @Test
  public void isBottomLeftTest() {
    problemDay6.ID1 = new Point(0, 1);
    problemDay6.ID2 = new Point(2, 2);
    problemDay6.ID3 = new Point(0, 0);

    assertTrue(problemDay6.isBottomLeft(3));
    assertFalse(problemDay6.isBottomLeft(4));
  }

  @Test
  public void triangulationTest() {
    problemDay6.ID1 = new Point(11, 20);
    problemDay6.ID2 = new Point(10, 22);
    problemDay6.ID3 = new Point(12, 20);

    problemDay6.distanceMap.clear();

    Set<Integer> corners = problemDay6.findCorners();
    corners.addAll(List.of(1, 2, 3));
    problemDay6.findDistances(corners);

    var distances = problemDay6.findDistanceFromEachPoint(corners, 7);

    var expected = List.of(new ProblemDay6.Pair(12, 22));
    var actual = problemDay6.findCoordinates(distances);
    assertEquals(expected, actual);
  }

}
