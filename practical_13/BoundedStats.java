public class BoundedStats {
    public static <N extends Number> double average(N[] values) 
    {
        if (values == null || values.length == 0) 
        {
            return 0.0;
        }
        double sum = 0.0;
        for (N val : values) 
        {
            sum += val.doubleValue();
        }

        return sum / values.length;
    }
    public static void main(String[] args) 
    {
        System.out.println("=== Bounded Generics Demo ===");
        Integer[] intArr = { 10, 20, 30, 40, 50 };
        System.out.printf("Integer Average: %.2f%n", average(intArr));
        Double[] doubleArr = { 12.5, 14.5, 18.0, 25.0 };
        System.out.printf("Double Average : %.2f%n", average(doubleArr));
        Long[] longArr = { 1000L, 2000L, 3000L, 4000L };
        System.out.printf("Long Average   : %.2f%n", average(longArr));
    }
}