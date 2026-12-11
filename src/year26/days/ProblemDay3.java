package year26.days;

import common.grid.CharGrid;
import common.location.Loc;
import year26.ProblemDay2026;

public class ProblemDay3 extends ProblemDay2026 {
  public ProblemDay3() {
    super(3);
  }

  private final char TREE = '#';
  private final char LAND = '.';

  private CharGrid grid;

  // ANSWER: 316
  @Override
  protected Object part1() {
    grid = new CharGrid(takeInput());

//    System.out.println(grid);

    return findSquaresInGrid();
  }

  private long findSquaresInGrid() {
    long totalSquareCount = 0;

    for (int i=0; i<grid.getRows(); i++) {
      for (int j=0; j<grid.getCols(); j++) {
        char ch = grid.charAt(new Loc(i, j));
        if (ch != TREE) continue;

        totalSquareCount += squaresMadeStartingWith(new Loc(i, j));
      }

    }

    return totalSquareCount;
  }

  private long squaresMadeStartingWith(Loc startFrom) {
    long squares = 0;

    long i = startFrom.getRow();
    for (long j=startFrom.getCol()+1; j<grid.getCols(); j++) {
      squares = getSquares(startFrom, squares, i, j);
    }

    long j = startFrom.getCol();
    for (i=startFrom.getRow()+1; i<grid.getRows(); i++) {
      squares = getSquares(startFrom, squares, i, j);
    }

    return squares;
  }

  private long getSquares(Loc startFrom, long squares, long i, long j) {
    char ch = grid.charAt(new Loc(i,j));

    if (ch != TREE) return squares;

    long sideLength = j - startFrom.getCol();

    if(validSquare(startFrom, sideLength)) {
      squares++;
//      System.out.println(startFrom + " sideLength: " + sideLength);
    }

    return squares;
  }

  private boolean validSquare(Loc startFrom, long sideLength) {
    if (sideLength == 0) return false;

    Loc topRight = new Loc(startFrom.getRow(), startFrom.getCol() + sideLength);
    Loc bottomRight = new Loc(startFrom.getRow() + sideLength, startFrom.getCol() + sideLength);
    Loc bottomLeft = new Loc(startFrom.getRow() + sideLength, startFrom.getCol());

    boolean allValid = grid.isValidLoc(topRight) && grid.isValidLoc(bottomRight) && grid.isValidLoc(bottomLeft);
    if (!allValid) return false;

    if (grid.charAt(topRight) != TREE) return false;
    if (grid.charAt(bottomRight) != TREE) return false;
    return grid.charAt(bottomLeft) == TREE;
  }

  @Override
  protected Object part2() {
    return null;
  }
}
