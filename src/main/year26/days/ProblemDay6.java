package year26.days;

import utils.StringUtils;
import year26.ProblemDay2026;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ProblemDay6 extends ProblemDay2026 {

  public ProblemDay6() {
    super(6);
  }

  protected Map<Integer, Set<Integer>> adj = new HashMap<>();

  protected Map<Pair, Integer> distanceMap = new HashMap<>();

  protected Set<Integer> visited = new HashSet<>();

  protected record Pair(Integer a, Integer b) implements Comparable<Pair> {
    @Override
    public int compareTo(Pair o) {
      if (this.a.equals(o.a)) {
        return Integer.compare(this.b, o.b);
      } else {
        return Integer.compare(this.a, o.a);
      }
    }
  }

  @Override
  protected Object part1() {
    reset();

    // Take input
    StringUtils.streamLines(takeInput())
            .forEach(this::addToAdjList);

    // Find the 4 corners, basically find points which only have 2 adjacent points
    Set<Integer> corners = findCorners();

    // From each corner, find the distance to each point in the grid, store it in the map
    // Map<Pair<Int,Int>, Int>
    // Map of (point, point) -> distance
    findDistances(corners);

    // Now that we know the distance between the corners
    // Find the length of the square, basically from one corner check the distance to other corners
    // 2 corners will have the same distance, that is the length of the square
    int squareLength = findSquareLength(corners);

    // Now go through the distance map
    // Filter based on the distance, it should be equal to the length of the side of the square
    // Store this in a list
    // After iterating through he entire map
    // Find the number with the highest frequency
    return findCenter(squareLength);

    // That is the center of the grid
  }

  @Override
  protected Object part2() {
    return null;
  }

  private void reset() {
    adj.clear();
    distanceMap.clear();
  }

  private void addToAdjList(String line) {
    Integer from = Integer.valueOf(line.substring(0, line.indexOf('-')));
    adj.computeIfAbsent(from, key -> new HashSet<>());

    List<Integer> connectsTo = Arrays.stream(line.substring(line.indexOf('-') + 1).split(","))
            .map(Integer::valueOf)
            .toList();

    connectsTo.forEach(point -> {
                      adj.computeIfAbsent(point, key -> new HashSet<>());
                      adj.get(from).add(point);
                      adj.get(point).add(from);
                    });
  }

  protected Set<Integer> findCorners() {
    return adj.entrySet().stream()
            .filter(item -> item.getValue().size() == 2)
            .map(Map.Entry::getKey)
            .collect(Collectors.toSet());
  }

  protected void findDistances(Set<Integer> corners) {
    corners.forEach(this::walkGrid);
  }

  private void walkGrid(Integer startFrom) {
    visited.clear();

    dfs(startFrom, startFrom, 0);
  }

  private void dfs(Integer startedFrom, Integer curr, Integer distance) {
    Pair pair = new Pair(startedFrom, curr);
    if (visited.contains(curr) && distanceMap.get(pair) <= distance) return;
    visited.add(curr);

    distanceMap.computeIfAbsent(pair, p -> Integer.MAX_VALUE);
    distanceMap.put(pair, Math.min(distanceMap.get(pair), distance));

    adj.get(curr).forEach(
            nxt -> dfs(startedFrom, nxt, distance + 1)
    );
  }

  protected int findSquareLength(Set<Integer> corners) {
    var c = corners.stream().toList();

    Integer dist1 = distanceMap.get(new Pair(c.get(0), c.get(1)));
    Integer dist2 = distanceMap.get(new Pair(c.get(0), c.get(2)));
    Integer dist3 = distanceMap.get(new Pair(c.get(0), c.get(3)));

    if (dist1.equals(dist2)) {
      return dist1;
    }

    if (dist1.equals(dist3)) {
      return dist1;
    }

    if (dist2.equals(dist3)) {
      return dist2;
    }

    return 0;
  }

  protected Integer findCenter(int squareLength) {
    return distanceMap.entrySet().stream()
            .filter(entry -> entry.getValue().equals(squareLength))
            .map(entry -> entry.getKey().b)
            .collect(Collectors.groupingBy(
                    Function.identity(),
                    Collectors.counting()
            ))
            .entrySet()
            .stream()
            .max(Map.Entry.comparingByValue())
            .map(Map.Entry::getKey)
            .orElse(-1);
  }
}
