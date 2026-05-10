public class Cone extends Shape {

    private double radius;
    private double height;

    /**
     * Parameterized constructor to initialize the cone's radius and height.
     * @param radius the radius of the cone's base
     * @param height the height of the cone
     */
    public Cone(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    /**
     * Returns the radius of the cone.
     * @return radius
     */
    public double getRadius() {
        return radius;
    }

    /**
     * Returns the height of the cone.
     * @return height
     */
    public double getHeight() {
        return height;
    }

    /**
     * Calculates the slant height of the cone.
     * @return sqrt(radius^2 + height^2)
     */
    private double slantHeight() {
        return Math.sqrt(Math.pow(radius, 2) + Math.pow(height, 2));
    }

    /**
     * Calculates the total surface area of the cone (base + lateral).
     * @return PI * r * (r + slant height)
     */
    @Override
    public double surface_area() {
        return Math.PI * radius * (radius + slantHeight());
    }

    /**
     * Calculates the volume of the cone.
     * @return (1/3) * PI * radius^2 * height
     */
    @Override
    public double volume() {
        return (1.0 / 3.0) * Math.PI * Math.pow(radius, 2) * height;
    }

    /**
     * Returns a formatted string with cone details.
     * @return string representation of the cone
     */
    @Override
    public String toString() {
        return String.format(
            "Cone          | Radius: %6.2f | Height: %6.2f | Surface Area: %10.4f | Volume: %10.4f",
            radius, height, surface_area(), volume()
        );
    }
}
