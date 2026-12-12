package year26.days;

import utils.StringUtils;
import year26.ProblemDay2026;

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

  // ANSWER: 1524
  @Override
  protected Object part2() {
    String barcode = takeInput().replace("\n", "");
    return getMinInstructions(barcode);
  }

  private boolean isValidRepeatingLength(int repeatingLength, String barcode) {
    char[] pattern = new char[repeatingLength];

    for (int i=0; i<barcode.length(); i++) {
      char currentChar = barcode.charAt(i);
      if (currentChar == UNKNOWN_CHARACTER) continue;

      int position = i % repeatingLength;
      if (pattern[position] == 0) pattern[position] = currentChar;
      else if (pattern[position] != currentChar) return false;
    }

    return true;
  }
}
