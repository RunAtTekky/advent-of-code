package common.grid;

import common.location.Loc;
import utils.StringUtils;

import java.util.Arrays;
import java.util.stream.IntStream;

public class CharGrid implements Grid {

  private char[][] grid;

  public CharGrid(char[][] grid) {
    this.grid = grid;
  }

  public CharGrid(String s) {
    this.grid = StringUtils.streamLines(s)
            .map(String::toCharArray)
            .toArray(char[][]::new);
  }

  @Override
  public IntStream iterate() {
    return Arrays.stream(grid)
            .map(String::new)
            .flatMapToInt(String::chars);
  }

  @Override
  public char[][] getGrid() {
    return grid;
  }

  @Override
  public boolean isValidLoc(Loc position) {
    return position.getRow() >= 0
            && position.getCol() >= 0
            && position.getRow() < getRows()
            && position.getCol() < getCols();
  }

  @Override
  public String toString() {
    StringBuilder res = new StringBuilder();
    res.append("\n");
    for (char[] line : grid) res.append(line).append("\n");

    return res.toString();
  }

  public long getRows() {
    return grid.length;
  }

  public long getCols() {
    return (getRows() > 0) ? grid[0].length : 0;
  }

  public char charAt(Loc position) {
    return grid[(int)position.getRow()][(int)position.getCol()];
  }
}
