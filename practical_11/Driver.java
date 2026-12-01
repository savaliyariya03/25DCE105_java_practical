import java.io.*;
public class Driver {
    public static void main(String[] args) 
    {
        String filename = "students.ser";
        Student[] originalStudents = {
            new Student(101, "Alice", "TOKEN_SECRET_A"),
            new Student(102, "Bob", "TOKEN_SECRET_B"),
            new Student(103, "Charlie", "TOKEN_SECRET_C")
        };
        System.out.println("--- Original Objects (Before Serialization) ---");
        for (Student s : originalStudents) 
        {
            System.out.println(s);
        }
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) 
        {
            out.writeObject(originalStudents);
            System.out.println("\nSuccessfully serialized array to " + filename);
        } 
        catch (IOException e) 
        {
            System.err.println("Serialization Error: " + e.getMessage());
        }
        Student[] loadedStudents = null;
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) 
        {
            loadedStudents = (Student[]) in.readObject();
            System.out.println("Successfully deserialized array from " + filename);
        } 
        catch (IOException | ClassNotFoundException e) 
        {
            System.err.println("Deserialization Error: " + e.getMessage());
        }
        System.out.println("\n--- Loaded Objects (After Deserialization) ---");
        if (loadedStudents != null) 
        {
            for (Student s : loadedStudents) 
            {
                System.out.println(s);
            }
        }
        System.out.println("\nNote: 'id' and 'name' survived, while transient 'sessionToken' reset to null.");
    }
}