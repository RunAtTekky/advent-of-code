package common.location;

import java.util.Objects;

public class Loc implements Comparable<Loc> {

  private final long row;
  private final long col;

  public Loc(long row, long col) {
    this.row = row;
    this.col = col;
  }

  @Override
  public int compareTo(Loc o) {
    return this.row == o.row
            ? Long.compare(this.col, o.col)
            : Long.compare(this.row, o.row);
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj) return true;
    if (obj == null || getClass() != obj.getClass()) return false;

    Loc point = (Loc) obj;

    return this.row == point.row && this.col == point.col;
  }

  @Override
  public int hashCode() {
    return Objects.hash(this.row, this.col);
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
