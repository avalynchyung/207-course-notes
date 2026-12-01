/**
 * Class for Rectangle.
 */
public class Rectangle {
  /**
   * Identifier for the width.
   */
  private double width;
  /**
   * Identifier for the height.
   */
  private double height;

  /**
   * Constructs Rectangle.
   *
   * @param h is the height of rectangle
   * @param w is the width of rectangle
   */
  public Rectangle(final double w, final double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Calculates the area.
   *
   * @return width * height
   */
  public double area() {
    return width * height;
  }

  /**
   * Scale the rectangle.
   *
   * @param factor is how much it checks
   */
  public void scale(final double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Checks if area is larger than other.
   *
   * @param other for other rectangle
   * @return boolean if area > other area
   */
  public boolean isLargerThan(final Rectangle other) {
    return area() > other.area();
  }
}
