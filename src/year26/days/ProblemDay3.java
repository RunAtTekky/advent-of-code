package year26.days;

import common.grid.CharGrid;
import common.location.Loc;
import year26.ProblemDay2026;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public class ProblemDay3 extends ProblemDay2026 {
  public ProblemDay3() {
    super(3);
  }

  private final char TREE = '#';
  private final char LAND = '.';

  private CharGrid grid;

  private record Square(Loc A, Loc B, Loc C, Loc D) implements Comparable<Square> {

    @Override
    public int compareTo(Square o) {
      int comp = this.A.compareTo(o.A);
      if (comp != 0) return comp;

      comp = this.B.compareTo(o.B);
      if (comp != 0) return comp;

      comp = this.C.compareTo(o.C);
      if (comp != 0) return comp;

      return this.D.compareTo(o.D);
    }

    Square sort() {
      Loc[] array = new Loc[]{A, B, C, D};
      Arrays.sort(array);
      return new Square(array[0], array[1], array[2], array[3]);
    }
  }

  Set<Square> validSquares = new HashSet<>();

  // ANSWER: 316
  @Override
  protected Object part1() {
    validSquares.clear();
    grid = new CharGrid(takeInput());

//    System.out.println(grid);

    findSquaresInGrid();
    return validSquares.size();
  }

  private void findSquaresInGrid() {
    for (int i=0; i<grid.getRows(); i++) {
      for (int j=0; j<grid.getCols(); j++) {
        char ch = grid.charAt(new Loc(i, j));
        if (ch != TREE) continue;

        squaresMadeStartingWith(new Loc(i, j));
      }
    }
  }

  private void squaresMadeStartingWith(Loc startFrom) {
    for (long i=startFrom.getRow(); i<grid.getRows(); i++) {
      for (long j=startFrom.getCol(); j<grid.getCols(); j++) {
        Loc point = new Loc(i, j);
        if (startFrom.equals(point)
                || grid.charAt(point) != TREE) continue;

        isValidSquare(startFrom, new Loc(i, j));
      }
    }
  }

  private boolean isValidSquare(Loc firstPoint, Loc secondPoint) {
    if (firstPoint.compareTo(secondPoint) == 0) return false;

    long horizontalDistance = secondPoint.getCol() - firstPoint.getCol();
    long verticalDistance = secondPoint.getRow() - firstPoint.getRow();

    Loc bottomRight = new Loc(secondPoint.getRow() + horizontalDistance, secondPoint.getCol() - verticalDistance);
    Loc bottomLeft = new Loc(bottomRight.getRow() - verticalDistance, bottomRight.getCol() - horizontalDistance);

    boolean allValid = grid.isValidLoc(bottomRight) && grid.isValidLoc(bottomLeft);
    if (!allValid) return false;

    if(grid.charAt(bottomRight) == TREE && grid.charAt(bottomLeft) == TREE) {
      validSquares.add(new Square(firstPoint, secondPoint, bottomRight, bottomLeft).sort());
      return true;
    }

    return false;
  }

  // ANSWER: 1273
  @Override
  protected Object part2() {
    grid = new CharGrid(takeInput());
    validSquares.clear();

    findSquaresInGrid();

    return validSquares.size();
  }

  private void printSquares(List<Square> squares) {
    StringBuilder sb = new StringBuilder();
    for (Square sq : squares) sb.append(sq).append('\n');
    System.out.println(sb);
  }
}
