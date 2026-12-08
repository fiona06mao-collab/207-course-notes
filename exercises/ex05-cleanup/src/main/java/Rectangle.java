/**
 * Represents a rectangle with a width and a height. Provides methods to calculate its area, scale
 * its dimensions, and compare its area with another rectangle.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Constructs a rectangle with the specified width and height.
   *
   * @param w the width of the rectangle
   * @param h the height of the rectangle
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Calculates the area of this rectangle.
   *
   * @return the area of this rectangle
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the width and height of this rectangle by the given factor.
   *
   * @param factor the factor by which to multiply both dimensions
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Determines whether this rectangle has a greater area than another rectangle.
   *
   * @param other the rectangle to compare with
   * @return true if this rectangle has a greater area than the other rectangle, false otherwise
   */
  public boolean isLargerThan(Rectangle other) {
    if (area() > other.area()) {
      return true;
    } else {
      return false;
    }
  }
}
