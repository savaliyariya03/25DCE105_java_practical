import java.lang.annotation.*;
import java.lang.reflect.Field;
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface NotBlank {}
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface MaxLength {
    int value();
}
class SignupForm {
    @NotBlank
    @MaxLength(20)
    String name;
    @NotBlank
    @MaxLength(30)
    String email;
    SignupForm(String name, String email) 
    {
        this.name = name;
        this.email = email;
    }
}
class Validator 
{
    public static String[] validate(Object obj) 
    {
        String[] errors = new String[10];
        int count = 0;
        Field[] fields = obj.getClass().getDeclaredFields();
        for (Field field : fields) 
        {
            try {
                field.setAccessible(true);
                Object value = field.get(obj);
                if (field.isAnnotationPresent(NotBlank.class)) 
                {
                    if (value == null || value.toString().trim().isEmpty()) 
                    {
                        errors[count++] = field.getName() + " must not be blank";
                    }
                }
                if (field.isAnnotationPresent(MaxLength.class)) 
                {
                    MaxLength max = field.getAnnotation(MaxLength.class);
                    if (value != null && value.toString().length() > max.value()) 
                    {
                        errors[count++] = field.getName() + " must be at most " + max.value() + " characters";
                    }
                }
            } catch (Exception e) 
            {
                System.out.println(e);
            }
        }
        String[] result = new String[count];
        for (int i = 0; i < count; i++) 
        {
            result[i] = errors[i];
        }
        return result;
    }
}
public class FormValidator 
{
    public static void main(String[] args) 
    {
        SignupForm form = new SignupForm("","verylongemailaddress123456789@example.com");
        String[] errors = Validator.validate(form);
        for (String error : errors) 
        {
            System.out.println(error);
        }
    }
}