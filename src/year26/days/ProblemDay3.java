package year26.days;

import common.grid.CharGrid;
import common.location.Loc;
import year26.ProblemDay2026;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ProblemDay3 extends ProblemDay2026 {
  public ProblemDay3() {
    super(3);
  }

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

    addAllValidSquares();
    return validSquares.size();
  }

  // ANSWER: 1273
  @Override
  protected Object part2() {
    validSquares.clear();
    grid = new CharGrid(takeInput());

    addAllValidSquares();
    return validSquares.size();
  }

  private void addAllValidSquares() {
    for (int i=0; i<grid.getRows(); i++) {
      for (int j=0; j<grid.getCols(); j++) {
        if (!isOnTree(new Loc(i, j))) continue;

        addSquaresMadeStartingWith(new Loc(i, j));
      }
    }
  }

  private boolean isOnTree(Loc point) {
    if (!grid.isValidLoc(point)) return false;

    char TREE = '#';
    return grid.charAt(point) == TREE;
  }

  private void addSquaresMadeStartingWith(Loc startFrom) {
    for (long i=startFrom.getRow(); i<grid.getRows(); i++) {
      for (long j=startFrom.getCol(); j<grid.getCols(); j++) {
        Loc point = new Loc(i, j);
        if (startFrom.equals(point)
                || !isOnTree(point)) continue;

        addValidSquare(startFrom, point);
      }
    }
  }

  private void addValidSquare(Loc firstPoint, Loc secondPoint) {
    long horizontalDistance = secondPoint.getCol() - firstPoint.getCol();
    long verticalDistance = secondPoint.getRow() - firstPoint.getRow();

    Loc bottomRight = new Loc(secondPoint.getRow() + horizontalDistance, secondPoint.getCol() - verticalDistance);
    Loc bottomLeft = new Loc(bottomRight.getRow() - verticalDistance, bottomRight.getCol() - horizontalDistance);

    // first and second points exist on the grid and are trees
    if(isOnTree(bottomRight) && isOnTree(bottomLeft)) {
      validSquares.add(new Square(firstPoint, secondPoint, bottomRight, bottomLeft).sort());
    }
  }

  private void printSquares(List<Square> squares) {
    StringBuilder sb = new StringBuilder();
    for (Square sq : squares) sb.append(sq).append('\n');
    System.out.println(sb);
  }
}
