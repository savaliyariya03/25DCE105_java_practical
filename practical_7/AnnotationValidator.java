import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
public class AnnotationValidator {
    public static String[] validate(Object obj) 
    {
        if (obj == null) 
        {
            return new String[0];
        }
        List<String> errors = new ArrayList<>();
        Class<?> current = obj.getClass();
        while (current != null && current != Object.class) 
        {
            Field[] fields = current.getDeclaredFields();
            for (Field field : fields) 
            {
                field.setAccessible(true);
                try 
                {
                    Object value = field.get(obj);
                    if (field.isAnnotationPresent(Positive.class)) 
                    {
                        Positive pos = field.getAnnotation(Positive.class);
                        if (value instanceof Number num) 
                        {
                            if (num.longValue() <= 0) 
                            {
                                errors.add(field.getName() + " " + pos.message() + " (current value: " + num + ")");
                            }
                        }
                    }
                    if (field.isAnnotationPresent(MaxLength.class)) 
                    {
                        MaxLength max = field.getAnnotation(MaxLength.class);
                        if (value != null && value.toString().length() > max.value()) 
                        {
                            errors.add(field.getName() + " " + max.message() + " " + max.value());
                        }
                    }
                } 
                catch (IllegalAccessException e) 
                {
                    System.out.println("Error reading field: " + e.getMessage());
                }
            }
            current = current.getSuperclass();
        }
        return errors.toArray(new String[0]);
    }
}