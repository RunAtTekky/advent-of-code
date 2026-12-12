package year26.days;

import year26.MicrowaveButton;
import year26.ProblemDay2026;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ProblemDay5 extends ProblemDay2026 {

  public ProblemDay5() {
    super(5);
  }

  private final Set<Long> possibleNumbers = new HashSet<>();
  private List<MicrowaveButton> buttonsAvailable = new ArrayList<>();
  private boolean isPart2;

  private static final int LIMIT = 3;

  // ANSWER: 21665
  @Override
  protected Object part1() {
    isPart2 = false;
    return solve();
  }

  // ANSWER: 40020712
  @Override
  protected Object part2() {
    isPart2 = true;
    return solve();
  }

  private Long solve() {
    reset();
    setButtonsAvailable();

    findAllPossibleNumbers(0L, new ArrayList<>());

    return possibleNumbers.stream()
            .mapToLong(Long::longValue)
            .sum();
  }

  private void findAllPossibleNumbers(Long currentNumber, List<MicrowaveButton> operations) {
    if (!possibleNumbers.add(currentNumber) && isPart2) return;

    if (!isPart2 && operations.size() >= Math.min(LIMIT, buttonsAvailable.size())) return;

    for (MicrowaveButton button : buttonsAvailable) {
      Long newNumber = button.applyOperation(currentNumber);

      if (newNumber <= 0L) continue;
      if (newNumber >= 10_000L) continue;

      operations.add(button);
      findAllPossibleNumbers(newNumber, operations);
      operations.removeLast();
    }
  }

  private void reset() {
    possibleNumbers.clear();
  }

  private void setButtonsAvailable() {
    buttonsAvailable = Arrays.stream(takeInput().split(" "))
            .map(button -> button.substring(1, button.length() - 1))
            .map(MicrowaveButton::findOperation)
            .toList();
  }
}
