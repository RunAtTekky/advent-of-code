package common.grid;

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
  public String toString() {
    StringBuilder res = new StringBuilder();
    res.append("\n");
    for (char[] line : grid) res.append(line).append("\n");

    return res.toString();
  }
}
