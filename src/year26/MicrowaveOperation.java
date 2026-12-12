package year26;

import java.util.List;

public abstract class MicrowaveOperation {
  public abstract Long applyOperation(Long current);

  public static class Add extends MicrowaveOperation{
    Long number;

    public Add(Long number) {
      this.number = number;
    }

    @Override
    public Long applyOperation(Long current) {
      return Long.valueOf(current.toString() + number.toString());
    }
  }

  public static class Multiple extends MicrowaveOperation {
    Long number;

    public Multiple(Long number) {
      this.number = number;
    }

    @Override
    public Long applyOperation(Long current) {
      return current * number;
    }
  }

  public static class Divide extends MicrowaveOperation {
    Long number;

    public Divide(Long number) {
      this.number = number;
    }

    @Override
    public Long applyOperation(Long current) {
      return current / number;
    }
  }

  public static class Transition extends MicrowaveOperation {
    Long from;
    Long to;

    public Transition(Long from, Long to) {
      this.from = from;
      this.to = to;
    }

    @Override
    public Long applyOperation(Long current) {
      return Long.valueOf(current.toString().replace(from.toString(), to.toString()));
    }
  }

  public static class Oct extends MicrowaveOperation {
    @Override
    public Long applyOperation(Long current) {
      return Long.valueOf(Long.toOctalString(current));
    }
  }

  public static class Backspace extends MicrowaveOperation {
    @Override
    public Long applyOperation(Long current) {
      if (current.toString().length() == 1) return 0L;

      return Long.valueOf(current.toString().substring(0, current.toString().length() - 1));
    }
  }

  public static MicrowaveOperation findOperation(String operation) {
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

  public static Long calculateValue(List<String> operations) {
    Long currentNumber = 0L;
    for (var operation : operations) {
      MicrowaveOperation op = MicrowaveOperation.findOperation(operation);
      currentNumber = op.applyOperation(currentNumber);
    }

    return currentNumber;
  }
}
