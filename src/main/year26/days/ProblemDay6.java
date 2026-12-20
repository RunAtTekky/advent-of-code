package year26.days;

import utils.StringUtils;
import year26.ProblemDay2026;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProblemDay6 extends ProblemDay2026 {

  public ProblemDay6() {
    super(6);
  }

  Map<Integer, List<Integer>> adj = new HashMap<>();

  Map<Pair, Integer> distanceMap = new HashMap<>();

  record Pair(Integer a, Integer b) {}

  @Override
  protected Object part1() {

    reset();

    // Take input
    StringUtils.streamLines(takeInput())
            .forEach(this::addToAdjList);

    // Find the 4 corners, basically find points which only have 2 adjacent points
    List<Integer> corners = findCorners();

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
    // TODO: Add to adj list
    return;
  }

  private List<Integer> findCorners() {
    return adj.entrySet().stream()
            .filter(item -> item.getValue().size() == 2)
            .map(Map.Entry::getKey)
            .toList();
  }

  private void findDistances(List<Integer> corners) {
    // TODO: Find distances from each corner to each point in the square grid
    return;
  }

  private int findSquareLength(List<Integer> corners) {
    // TODO: Find the length of the square by checking the distance between corners
    return 0;
  }

  private int findCenter(int squareLength) {
    // TODO: Given the length of the square find the center
    return 0;
  }
}
