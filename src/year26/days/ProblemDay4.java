package year26.days;

import common.grid.CharGrid;
import utils.StringUtils;
import year26.ProblemDay2026;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

public class ProblemDay4 extends ProblemDay2026 {

  public ProblemDay4() {
    super(4);
  }

  private static final Character UNKNOWN_CHARACTER = '?';

  // ANSWER: 8023
  @Override
  protected Object part1() {
    return StringUtils.streamLines(takeInput())
            .map(this::getMinInstructions)
            .mapToLong(Long::longValue)
            .sum();
  }


  private long getMinInstructions(String barcode) {
    return IntStream.rangeClosed(1, barcode.length())
            .filter(i -> this.isValidRepeatingLength(i, barcode))
            .findFirst()
            .orElse(-1);
  }

  @Override
  protected Object part2() {
    return null;
  }

  private boolean isValidRepeatingLength(int repeatingLength, String barcode) {
    Map<Integer, Character> map = new HashMap<>();

    for (int i=0; i<barcode.length(); i+=repeatingLength) {
      for (int j=0; j<repeatingLength && (i+j) < barcode.length(); j++) {
        int currentIdx = i + j;
        Character currentChar = barcode.charAt(currentIdx);

        if (currentChar.equals(UNKNOWN_CHARACTER)) continue;

        map.computeIfAbsent(currentIdx%repeatingLength, idx -> currentChar);

        if (!map.get(currentIdx%repeatingLength).equals(currentChar)) return false;
      }
    }

    return true;
  }
}
