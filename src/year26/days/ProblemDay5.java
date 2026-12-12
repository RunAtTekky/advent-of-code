package year26.days;

import year26.MicrowaveOperation;
import year26.ProblemDay2026;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ProblemDay5 extends ProblemDay2026 {

  public ProblemDay5() {
    super(5);
  }

  Set<Long> possibleNumbers = new HashSet<>();
  List<String> buttonsAvailable = new ArrayList<>();

  private static final int LIMIT = 3;

  // ANSWER: 21665
  @Override
  protected Object part1() {
    clearOtherVariablesAndSetButton();

    backtrackAllCombinations(
            new ArrayList<>(Collections.nCopies(buttonsAvailable.size(), false)),
            new ArrayList<>()
    );

    return possibleNumbers.stream()
            .mapToLong(Long::longValue)
            .sum();
  }

  // ANSWER: 40020712
  @Override
  protected Object part2() {
    clearOtherVariablesAndSetButton();

    findAllPossibleNumbers(0L);

    return possibleNumbers.stream()
            .mapToLong(Long::longValue)
            .sum();
  }

  private void backtrackAllCombinations(List<Boolean> taken, List<String> operations) {
    possibleNumbers.add(MicrowaveOperation.calculateValue(operations));

    if (operations.size() >= Math.min(LIMIT,buttonsAvailable.size())) return;

    for (int i=0; i<buttonsAvailable.size(); i++) {
      taken.set(i, true);
      operations.add(buttonsAvailable.get(i));
      backtrackAllCombinations(taken, operations);

      operations.removeLast();
      taken.set(i, false);
    }
  }

  private void findAllPossibleNumbers(Long currentNumber) {
    if (!possibleNumbers.add(currentNumber)) return;

    for (String button : buttonsAvailable) {
      MicrowaveOperation op = MicrowaveOperation.findOperation(button);

      Long newNumber = op.applyOperation(currentNumber);

      if (newNumber <= 0L) continue;
      if (newNumber >= 10_000L) continue;

      findAllPossibleNumbers(newNumber);
    }
  }

  private void clearOtherVariablesAndSetButton() {
    possibleNumbers.clear();
    buttonsAvailable = Arrays.stream(takeInput().split(" "))
            .map(button -> button.substring(1, button.length() - 1))
            .toList();
  }
}
