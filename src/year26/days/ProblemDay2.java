package year26.days;

import utils.StringUtils;
import year26.ProblemDay2026;

import java.util.Arrays;
import java.util.Collections;

public class ProblemDay2 extends ProblemDay2026 {

  public ProblemDay2() {
    super(2);
  }

  final String waypoints = "roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv";
  final String doubleWaypoints = waypoints + waypoints;


  @Override
  protected Object part1() {
    String input = takeInput();

    int currentIdx = 0;
    int totalDistance = 0;

    for (char ch : input.toCharArray()) {
      int startAt = waypoints.charAt(currentIdx) == ch ? currentIdx + 1 : currentIdx;
      int foundAt = doubleWaypoints.indexOf(ch, startAt);

      totalDistance += foundAt - currentIdx;

      foundAt %= waypoints.length();

      currentIdx = foundAt;
    }

    return totalDistance;
  }

  @Override
  protected Object part2() {
    return null;
  }
}
