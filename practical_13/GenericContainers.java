class Box<T> {
    private T item;
    public void set(T item) 
    {
        this.item = item;
    }
    public T get() 
    {
        return item;
    }
    @Override
    public String toString() 
    {
        return "Box[" + item + "]";
    }
}
class Pair<A, B> {
    private final A first;
    private final B second;
    public Pair(A first, B second) 
    {
        this.first = first;
        this.second = second;
    }
    public A getFirst() 
    {
        return first;
    }
    public B getSecond() 
    {
        return second;
    }
    @Override
    public String toString() 
    {
        return "Pair(" + first + ", " + second + ")";
    }
}
public class GenericContainers {
    public static <E> E getFirst(E[] array) 
    {
        if (array == null || array.length == 0) 
        {
            return null;
        }
        return array[0];
    }
    public static void main(String[] args) 
    {
        System.out.println("=== Generic Containers Demo ===");
        Box<String> stringBox = new Box<>();
        stringBox.set("Hello Generics");
        String strVal = stringBox.get(); 
        System.out.println("String Box: " + strVal);
        Box<Integer> intBox = new Box<>();
        intBox.set(12345);
        Integer intVal = intBox.get(); 
        System.out.println("Integer Box: " + intVal);
        Pair<String, Double> productPrice = new Pair<>("Laptop", 54999.50);
        String productName = productPrice.getFirst();
        Double price = productPrice.getSecond();
        System.out.println("\nProduct: " + productName + " | Price: ₹" + price);
        Pair<Integer, String> student = new Pair<>(101, "Alice");
        System.out.println("Student ID: " + student.getFirst() + ", Name: " + student.getSecond());
        System.out.println("\n=== Generic getFirst() Method ===");
        String[] names = { "Charlie", "David", "Emma" };
        Integer[] scores = { 95, 88, 72 };
        Double[] temperatures = { 36.5, 37.2, 38.0 };
        System.out.println("First name: " + getFirst(names));
        System.out.println("First score: " + getFirst(scores));
        System.out.println("First temperature: " + getFirst(temperatures));
    }
}