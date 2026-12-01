import java.io.Serializable;
public class Student implements Serializable {
    private static final long serialVersionUID = 1L;
    private int id;
    private String name;
    private transient String sessionToken;
    public Student(int id, String name, String sessionToken) 
    {
        this.id = id;
        this.name = name;
        this.sessionToken = sessionToken;
    }
    @Override
    public String toString() 
    {
        return "Student[id=" + id + ", name=" + name + ", sessionToken=" + sessionToken + "]";
    }
}