package year26.days;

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
  Set<List<String>> possibleCombinations = new HashSet<>();

  private static final int LIMIT = 3;

  @Override
  protected Object part1() {
    clear();
    buttonsAvailable = Arrays.stream(takeInput().split(" "))
            .map(button -> button.substring(1, button.length() - 1))
            .toList();

    findAllPossibleCombinations();

    possibleCombinations.stream()
            .filter(comb -> comb.size() <= LIMIT)
            .mapToLong(this::calculateValue)
            .forEach(comb -> possibleNumbers.add(comb));

    return possibleNumbers.stream()
            .mapToLong(Long::longValue)
            .sum();
  }

  // ANSWER: 40020712
  @Override
  protected Object part2() {
    clear();
    buttonsAvailable = Arrays.stream(takeInput().split(" "))
            .map(button -> button.substring(1, button.length() - 1))
            .toList();

    findAllPossibleNumbers(0L);

    return possibleNumbers.stream()
            .mapToLong(Long::longValue)
            .sum();
  }

  private void findAllPossibleCombinations() {
    List<Boolean> taken = new ArrayList<>(Collections.nCopies(buttonsAvailable.size(), false));

    backtrackAllCombinations(taken, new ArrayList<>());
  }

  private void backtrackAllCombinations(List<Boolean> taken, List<String> operations) {
    possibleCombinations.add(new ArrayList<>(operations));

    if (operations.size() >= Math.min(LIMIT,buttonsAvailable.size())) {
      return;
    }

    for (int i=0; i<buttonsAvailable.size(); i++) {
      taken.set(i, true);
      operations.add(buttonsAvailable.get(i));
      backtrackAllCombinations(taken, operations);

      operations.removeLast();
      taken.set(i, false);
    }
  }

  private Long calculateValue(List<String> operations) {
    Long currentNumber = 0L;
    for (var operation : operations) {
      MicrowaveOperation op = findOperation(operation);
      currentNumber = op.applyOperation(currentNumber);
    }

    return currentNumber;
  }

  private MicrowaveOperation findOperation(String operation) {
    if (operation.contains("*")) {
      return new Multiple(Long.valueOf(operation.substring(1)));
    } else if (operation.contains("/")) {
      return new Divide(Long.valueOf(operation.substring(1)));
    } else if (operation.contains("->")) {
      return new Transition(
              Long.valueOf(operation.substring(0, operation.indexOf("-"))),
              Long.valueOf(operation.substring(operation.indexOf(">") + 1))
      );
    } else if (operation.contains("oct")) {
      return new Oct();
    } else if (operation.contains("bksp")) {
      return new Backspace();
    } else {
      return new Add(Long.valueOf(operation));
    }
  }

  private abstract static class MicrowaveOperation {
    abstract Long applyOperation(Long current);
  }

  private static class Add extends MicrowaveOperation {
    Long number;

    Add(Long number) {
      this.number = number;
    }

    @Override
    Long applyOperation(Long current) {
      return Long.valueOf(current.toString() + number.toString());
    }
  }

  private static class Multiple extends MicrowaveOperation {
    Long number;

    Multiple(Long number) {
      this.number = number;
    }

    @Override
    Long applyOperation(Long current) {
      return current * number;
    }
  }

  private static class Divide extends MicrowaveOperation {
    Long number;

    Divide(Long number) {
      this.number = number;
    }

    @Override
    Long applyOperation(Long current) {
      return current / number;
    }
  }

  private static class Transition extends MicrowaveOperation {
    Long from;
    Long to;

    Transition(Long from, Long to) {
      this.from = from;
      this.to = to;
    }

    @Override
    Long applyOperation(Long current) {
      return Long.valueOf(current.toString().replace(from.toString(), to.toString()));
    }
  }

  private static class Oct extends MicrowaveOperation {
    @Override
    Long applyOperation(Long current) {
      return Long.valueOf(Long.toOctalString(current));
    }
  }

  private static class Backspace extends MicrowaveOperation {
    @Override
    Long applyOperation(Long current) {
      if (current.toString().length() == 1) return 0L;

      return Long.valueOf(current.toString().substring(0, current.toString().length() - 1));
    }
  }

  private void findAllPossibleNumbers(Long currentNumber) {
    if (!possibleNumbers.add(currentNumber)) return;

    for (String button : buttonsAvailable) {
      MicrowaveOperation op = findOperation(button);

      Long newNumber = op.applyOperation(currentNumber);

      if (newNumber <= 0L) continue;
      if (newNumber >= 10_000L) continue;

      findAllPossibleNumbers(newNumber);
    }
  }

  private void clear() {
    possibleNumbers.clear();
    possibleCombinations.clear();
  }
}
