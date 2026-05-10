public class Cylinder extends Shape {

    private double radius;
    private double height;

    /**
     * Parameterized constructor to initialize the cylinder's radius and height.
     * @param radius the radius of the cylinder's base
     * @param height the height of the cylinder
     */
    public Cylinder(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    /**
     * Returns the radius of the cylinder.
     * @return radius
     */
    public double getRadius() {
        return radius;
    }

    /**
     * Returns the height of the cylinder.
     * @return height
     */
    public double getHeight() {
        return height;
    }

    /**
     * Calculates the surface area of the cylinder (both bases + lateral).
     * @return 2 * PI * r * (r + h)
     */
    @Override
    public double surface_area() {
        return 2 * Math.PI * radius * (radius + height);
    }

    /**
     * Calculates the volume of the cylinder.
     * @return PI * radius^2 * height
     */
    @Override
    public double volume() {
        return Math.PI * Math.pow(radius, 2) * height;
    }

    /**
     * Returns a formatted string with cylinder details.
     * @return string representation of the cylinder
     */
    @Override
    public String toString() {
        return String.format(
            "Cylinder      | Radius: %6.2f | Height: %6.2f | Surface Area: %10.4f | Volume: %10.4f",
            radius, height, surface_area(), volume()
        );
    }
}
