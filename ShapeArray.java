public class ShapeArray {

    public static void main(String[] args) {

        // -------------------------------------------------------
        // Test Case 1 — Standard values
        // -------------------------------------------------------
        System.out.println("=============================================================");
        System.out.println("               SHAPE ARRAY — TEST CASE 1                    ");
        System.out.println("=============================================================");

        Sphere   sphere   = new Sphere(5.0);
        Cylinder cylinder = new Cylinder(3.0, 7.0);
        Cone     cone     = new Cone(4.0, 9.0);

        Shape[] shapeArray = { sphere, cylinder, cone };

        for (Shape s : shapeArray) {
            System.out.println(s.toString());
        }

        // -------------------------------------------------------
        // Test Case 2 — Smaller decimal values
        // -------------------------------------------------------
        System.out.println();
        System.out.println("=============================================================");
        System.out.println("               SHAPE ARRAY — TEST CASE 2                    ");
        System.out.println("=============================================================");

        Shape[] shapeArray2 = {
            new Sphere(2.5),
            new Cylinder(1.5, 4.0),
            new Cone(2.0, 6.0)
        };

        for (Shape s : shapeArray2) {
            System.out.println(s.toString());
        }

        // -------------------------------------------------------
        // Test Case 3 — Larger values
        // -------------------------------------------------------
        System.out.println();
        System.out.println("=============================================================");
        System.out.println("               SHAPE ARRAY — TEST CASE 3                    ");
        System.out.println("=============================================================");

        Shape[] shapeArray3 = {
            new Sphere(10.0),
            new Cylinder(8.0, 15.0),
            new Cone(6.0, 20.0)
        };

        for (Shape s : shapeArray3) {
            System.out.println(s.toString());
        }

        System.out.println("=============================================================");
    }
}
