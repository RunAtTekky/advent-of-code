package year26;

import utils.StringUtils;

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
    String input = takeInput();

    return StringUtils.streamLines(input)
            .map(Integer::valueOf)
            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
            .entrySet()
            .stream()
            .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
            .limit(3)
            .map(Map.Entry::getKey)
            .reduce(1, (a,b) -> a * b);
  }

  @Override
  protected Object part2() {
    return null;
  }
}
