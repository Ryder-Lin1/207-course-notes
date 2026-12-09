/**
 * Represents a rectangle with a width and height.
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
    public Rectangle(double w,double h){
        this.width=w;
        this.height=h;
    }
    /**
     * Calculates the area of the rectangle.
     *
     * @return the area of the rectangle
     */

    public double area(){
        return width*height;
    }

    /**
     * scales the rectangle
     * @param factor
     */
    public void scale(double factor) {
      width = width * factor;
      height = height * factor;
    }
    /**
     *  check wether rectsangle larger than other
     * @param otehr rectangle
     * @return the boolean wether rectangle bigger than other rectangle
     */

    public boolean isLargerThan(Rectangle other){
        if(area() > other.area())
            return true;
        else
            return false;
    }
}
