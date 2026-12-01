import java.lang.annotation.*;
import java.lang.reflect.Method;
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface Run {
}
class MyTests {
    @Run
    public void testOne() 
    {
        System.out.println("Test One Running");
    }
    @Run
    public void testTwo() 
    {
        System.out.println("Test Two Running");
    }
    public void normalMethod() 
    {
        System.out.println("Normal Method");
    }
    @Run
    public void testThree() 
    {
        System.out.println("Test Three Running");
    }
}
public class MiniTestRunner 
{
    public static void main(String[] args) 
    {
        MyTests obj = new MyTests();
        Method[] methods = obj.getClass().getDeclaredMethods();
        int count = 0;
        for (Method method : methods) 
        {
            if (method.isAnnotationPresent(Run.class)) 
            {
                try 
                {
                    method.invoke(obj);
                    count++;
                } catch (Exception e) 
                {
                    System.out.println(e);
                }
            }
        }
        System.out.println("Total tests run: " + count);
    }
}