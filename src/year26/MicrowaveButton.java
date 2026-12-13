package year26;

public sealed interface MicrowaveButton {
  long apply(long current);

  record Add(long number) implements MicrowaveButton {
    public long apply(long current) {
      return current * 10 + number;
    }
  }

  record Multiply(long number) implements MicrowaveButton {
    public long apply(long current) {
      return number * current;
    }
  }

  record Divide(long number) implements MicrowaveButton {
    public long apply(long current) {
      return current / number;
    }
  }

  record Replace(long from, long to) implements MicrowaveButton {
    public long apply(long current) {
      return Long.parseLong(Long.toString(current).replace("" + from, "" + to));
    }
  }

  record Oct() implements MicrowaveButton {
    public long apply(long current) {
      return Long.parseLong(Long.toOctalString(current));
    }
  }

  record Backspace() implements MicrowaveButton {
    public long apply(long current) {
      return current / 10;
    }
  }

  static MicrowaveButton parse(String operation) {
    if (operation.equals("oct")) { return new Oct(); }
    if (operation.equals("bksp")) { return new Backspace(); }
    if (operation.startsWith("*")) { return new Multiply(Long.parseLong(operation.substring(1))); }
    if (operation.startsWith("/")) { return new Divide(Long.parseLong(operation.substring(1))); }
    if (operation.contains("->")) {
      String[] operands = operation.split("->");
      return new Replace(Long.parseLong(operands[0]), Long.parseLong(operands[1]));
    }
    return new Add(Long.parseLong(operation));
  }
}
