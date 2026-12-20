package year26.days;

import utils.StringUtils;
import year26.ProblemDay2026;

import java.awt.*;
import java.util.ArrayList;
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

    StringUtils.streamLines(takeInput())
            .forEach(this::addToAdjList);

    Set<Integer> corners = findCorners();

    findDistances(corners);

    int squareLength = findSquareLength(corners);

    return findCenter(squareLength);
  }

  @Override
  protected Object part2() {
    reset();

    StringUtils.streamLines(takeInput())
            .forEach(this::addToAdjList);

//    var res = adj.entrySet()
//            .stream()
//            .max(Map.Entry.comparingByKey())
//            .map(Map.Entry::getKey)
//            .orElse(-1);

    // Get the bottom left corner
    // Check which corner gives the following coordinates
    // The light with ID 1 goes at coordinates 47,30.
    // The light with ID 2 goes at coordinates 29,59.
    // The light with ID 3 goes at coordinates 56,35.

    // This way we will be able to get the bottom left corner
    // Then we can check what is the distance between this and ID 2026
    // Problem is we can only get the distance
    // Not the coordinates

    // So we will have to change the entire data structure of how we are storing distance

    // What we can do is find the distance from all the 4 corners and find the position of the point
    // Can we figure out what the coordinates of a point will be if we are given the distance from all 4 corners?
    // If we can do this
    // We will be able to get the distance of all the points
    // We can check for ID 1, ID 2 and ID 3
    // Try to figure out the bottom left corner

    // Now when we get the bottom left corner then we can find the coordinates of the point 2026
    // when we are given the distances from all the corners
    Set<Integer> corners = findCorners();
    corners.addAll(List.of(1, 2, 3));
//    System.out.println(corners);
    findDistances(corners);
//    System.out.println(distanceMap);

    var distances = findDistanceFromEachPoint(corners, 2026);
//    System.out.println(distances);

    List<Pair> res = findCoordinates(distances);
    System.out.println(res);
    return res;
  }

//  private Pair triangulate(Integer target) {
//    Integer dist1 = distanceMap.get(new Pair(1, target));
//    Integer dist2 = distanceMap.get(new Pair(2, target));
//    Integer dist3 = distanceMap.get(new Pair(3, target));
//
//    /*
//    a^2 + b^2 = r^2
//    c^2 + d^2 = s^2
//    e^2 + f^2 = t^2
//
//     */
//
//  }


  protected List<Pair> findCoordinates(Map<Integer, Integer> distances) {
    List<Pair> coordinates = new ArrayList<>();

    for (int row=0; row<=2500; row++) {
      for (int col=0; col<=2500; col++) {
        if (allMatch(distances, row, col)) {
          coordinates.add(new Pair(row, col));
        }
      }
    }

    return coordinates;
  }

  private boolean allMatch(Map<Integer, Integer> distances, int row, int col) {
    Point point = new Point(row, col);

    if (!distances.get(1).equals(getDistanceBetween(ID1, point))) return false;
    if (!distances.get(2).equals(getDistanceBetween(ID2, point))) return false;
    return distances.get(3).equals(getDistanceBetween(ID3, point));
  }

  private Integer getDistanceBetween(Point first, Point second) {
    return Math.abs(first.x - second.x) + Math.abs(first.y - second.y);
  }

  protected Map<Integer, Integer> findDistanceFromEachPoint(Set<Integer> corners, Integer target) {
    Map<Integer, Integer> map = new HashMap<>();
    corners.forEach(
            corner -> map.put(corner, distanceMap.get(new Pair(corner, target)))
    );
    return map;
  }

  protected Point ID1 = new Point(47, 30);
  protected Point ID2 = new Point(29, 59);
  protected Point ID3 = new Point(56, 35);
  // The light with ID 1 goes at coordinates 47,30.
  // The light with ID 2 goes at coordinates 29,59.
  // The light with ID 3 goes at coordinates 56,35.

  private Integer findBottomLeftCorner(Set<Integer> corners) {
    return corners.stream()
            .filter(this::isBottomLeft)
            .findFirst()
            .orElse(-1);
  }

  protected boolean isBottomLeft(Integer corner) {
    int requiredDIstance = (int) (ID1.getX() + ID1.getY());
    Integer actualDistance = distanceMap.get(new Pair(corner, 1));
//    System.out.println(actualDistance);

    if (!actualDistance.equals(requiredDIstance)) return false;

    requiredDIstance = (int) (ID2.getX() + ID2.getY());
    actualDistance = distanceMap.get(new Pair(corner, 2));
    if (!actualDistance.equals(requiredDIstance)) return false;

    requiredDIstance = (int) (ID3.getX() + ID3.getY());
    actualDistance = distanceMap.get(new Pair(corner, 3));
    return actualDistance.equals(requiredDIstance);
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
