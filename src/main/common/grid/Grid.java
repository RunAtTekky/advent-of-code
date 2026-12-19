package common.grid;

import common.location.Loc;

import java.util.stream.IntStream;

public interface Grid {
  IntStream iterate();

  char[][] getGrid();

  boolean isValidLoc(Loc position);
}
