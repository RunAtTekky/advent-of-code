package common.grid;

import java.util.stream.IntStream;

public interface Grid {
  IntStream iterate();

  char[][] getGrid();
}
