package common.location;

public class Loc implements Comparable<Loc> {

  private final long row;
  private final long col;

  public Loc(long row, long col) {
    this.row = row;
    this.col = col;
  }

  @Override
  public int compareTo(Loc o) {
    return 0;
  }

  public long getCol() {
    return col;
  }

  public long getRow() {
    return row;
  }

  @Override
  public String toString() {
    return "{row: " + row + ", col: " + col + "}";
  }
}
