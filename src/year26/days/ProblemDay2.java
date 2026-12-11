package year26.days;

import utils.StringUtils;
import year26.ProblemDay2026;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ProblemDay2 extends ProblemDay2026 {

  public ProblemDay2() {
    super(2);
  }

  final String waypoints = "roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv";
  final String doubleWaypoints = waypoints + waypoints;

  private int currentIdx = 0;
  private int totalDistance = 0;

  private void resetVariables() {
    this.currentIdx = 0;
    this.totalDistance = 0;
  }

  @Override
  protected Object part1() {
    resetVariables();

    String input = takeInput();

    for (char ch : input.toCharArray()) {
      int startAt = waypoints.charAt(currentIdx) == ch ? currentIdx + 1 : currentIdx;
      int foundAt = doubleWaypoints.indexOf(ch, startAt);

      totalDistance += foundAt - currentIdx;

      foundAt %= waypoints.length();

      currentIdx = foundAt;
    }

    return totalDistance;
  }

  // ANSWER: 5683
  @Override
  protected Object part2() {
    resetVariables();

    String input = takeInput();

    Arrays.sort(input.toCharArray());

    var frequencyMap = StringUtils.streamCharacters(input)
            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

//    System.out.println(frequencyMap);

    int sz = input.length();
    while (sz-- > 0) {
      Furthest furthest = furthestCharacter(frequencyMap.keySet());

      frequencyMap.computeIfPresent(furthest.ch(), (key, val) -> {
        long updated = val - 1;
        return updated == 0 ? null : updated;
      });

//      System.out.println("dist: " + furthest.dist() + " total: " + (totalDistance + furthest.dist()));

      totalDistance += furthest.dist();
      currentIdx = (currentIdx + furthest.dist()) % waypoints.length();
    }

    return totalDistance;
  }

  private record Furthest(char ch, int dist) {}

  private Furthest furthestCharacter(Set<Character> set) {
    return set.stream()
            .map(ch -> new Furthest(ch, doubleWaypoints.indexOf(ch, currentIdx + 1) - currentIdx))
            .max(Comparator.comparing(Furthest::dist))
            .orElse(new Furthest('a', 100));
  }
}
