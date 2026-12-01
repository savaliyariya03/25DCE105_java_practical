public class PasswordChecker
{
    public static boolean checkLength(String pw)
    {
        return pw != null && pw.length()>=8;
    }
    public static boolean checkUpperCase(String pw)
    {
        return pw != null && pw.matches(".*[A-Z].*");
    }
    public static boolean checkDigit(String pw)
    {
        return pw != null && pw.matches(".*[0-9].*");
    }
    public static boolean checkSpecialChar(String pw)
    {
        return pw != null && pw.matches(".*[^a-zA-Z0-9].*");
    }
    public static String strength(String pw)
    {
        int count = 0;
        if(checkLength(pw))
        {
            count++;
        }
        if(checkUpperCase(pw))
        {
            count++;
        }
        if(checkDigit(pw))
        {
            count++;
        }
        if(checkSpecialChar(pw))
        {
            count++;
        }
        if(count <= 1)
        {
            return "Weak";
        }
        else if(count<=3)
        {
            return "Medium";
        }
        else
        {
            return "Strong";
        }
    }
    public static void printRuleStatus(String pw) {
        {
            System.out.println("Password: \"" + pw + "\"");
            System.out.println(" - Length >=8 " + (checkLength(pw) ? "Passed" : "Failed"));
            System.out.println(" - Uppercase letter: " + (checkUpperCase(pw) ? "Passed" : "Failed"));
            System.out.println(" - Digit: " + (checkDigit(pw) ? "Passed" : "Failed"));
            System.out.println(" - Special character: " + (checkSpecialChar(pw) ? "Passed" : "Failed"));
            System.out.println(" Result: " + strength(pw) + "\n");
        }
    }
}