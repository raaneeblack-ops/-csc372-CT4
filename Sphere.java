public class Sphere extends Shape {

    private double radius;

    /**
     * Parameterized constructor to initialize the sphere's radius.
     * @param radius the radius of the sphere
     */
    public Sphere(double radius) {
        this.radius = radius;
    }

    /**
     * Returns the radius of the sphere.
     * @return radius
     */
    public double getRadius() {
        return radius;
    }

    /**
     * Calculates the surface area of the sphere.
     * @return 4 * PI * radius^2
     */
    @Override
    public double surface_area() {
        return 4 * Math.PI * Math.pow(radius, 2);
    }

    /**
     * Calculates the volume of the sphere.
     * @return (4/3) * PI * radius^3
     */
    @Override
    public double volume() {
        return (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
    }

    /**
     * Returns a formatted string with sphere details.
     * @return string representation of the sphere
     */
    @Override
    public String toString() {
        return String.format(
            "Sphere        | Radius: %6.2f | Surface Area: %10.4f | Volume: %10.4f",
            radius, surface_area(), volume()
        );
    }
}
