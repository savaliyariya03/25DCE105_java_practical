public class Driver {
    public static void main(String[] args) {
        Shape[] shapes = {
            new Circle(5.0),
            new Rectangle(4.0,6.0),
            new Triangle(3.0, 8.0),
            new Circle(2.5)
        };
        double runningTotal = 0.0;
        Shape largestShape = null;
        double maxArea = -1.0;
        for(Shape s : shapes)
        {
            double a = s.area();
            runningTotal += a;
            System.out.printf("%s -> Area: %.2f | Running Total: %.2f%n", s, a, runningTotal);
            if(a>maxArea)
            {
                maxArea = a;
                largestShape  =s;
            }
            System.out.printf("\nTotal Area: %.2f%n", runningTotal);
            System.out.printf("Largest Shape: %s with area %.2f%n", largestShape, maxArea);
        }
    }
}
