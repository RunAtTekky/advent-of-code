package year26.days;

import utils.StringUtils;
import year26.ProblemDay2026;

import java.util.Comparator;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ProblemDay1 extends ProblemDay2026 {

  public ProblemDay1() {
    super(1);
  }

  @Override
  protected Object part1() {
    return solve(Map.Entry.comparingByValue(Comparator.reverseOrder()));
  }

  @Override
  protected Object part2() {
    return solve(Map.Entry.comparingByValue());
  }

  private int solve(Comparator<Map.Entry<Integer,Long>> comparator) {
    String input = takeInput();

    return StringUtils.streamIntegerLines(input)
            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
            .entrySet()
            .stream()
            .sorted(Map.Entry.comparingByValue())
            .limit(3)
            .map(Map.Entry::getKey)
            .reduce(1, (a,b) -> a * b);
  }
}
