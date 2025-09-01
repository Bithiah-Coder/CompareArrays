public class Circle {
    private double radius;  // the circle's radius
    private static int numberOfObjects = 0;  // count of how many circles made

    public Circle() {
        radius = 1;  // default radius
        numberOfObjects++;
    }

    public Circle(double r) {
        if (r >= 0) {
            radius = r;
        } else {
            radius = 1;  // fallback if negative radius given
            System.out.println("Invalid radius, set to 1");
        }
        numberOfObjects++;
    }

    // get radius value
    public double getRadius() {
        return radius;
    }

    // set radius value (only if positive)
    public void setRadius(double r) {
        if (r >= 0) {
            radius = r;
        } else {
            System.out.println("Radius can't be negative. No change made.");
        }
    }

    // get total circles created
    public static int getNumberOfObjects() {
        return numberOfObjects;
    }

    // calculate area of the circle
    public double getArea() {
        return radius * radius * Math.PI;
    }
}
