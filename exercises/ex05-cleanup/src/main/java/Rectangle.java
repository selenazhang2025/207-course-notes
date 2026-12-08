/** A rectangle, described by its width and its height. */
public class Rectangle {

  private double width;
  private double height;

  /**
   * Creates a rectangle with the given width and height.
   *
   * @param width the width of the rectangle
   * @param height the height of the rectangle
   */
  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  /**
   * Returns the area of this rectangle.
   *
   * @return the width of this rectangle multiplied by its height
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales this rectangle, multiplying both its width and its height by the given factor.
   *
   * @param factor the amount to scale this rectangle by
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Reports whether this rectangle has a larger area than another rectangle.
   *
   * @param other the rectangle to compare this one with
   * @return true if and only if this rectangle's area is greater than other's
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
