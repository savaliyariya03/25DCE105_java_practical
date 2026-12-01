public class Driver {
    public static void main(String[] args)
    {
        String[] testPasswords = {
            "abc",
            "password",
            "pass123",
            "Abcd1234!"
        };
        for(String pw : testPasswords)
        {
            PasswordChecker.printRuleStatus(pw);
        }
    }
}
