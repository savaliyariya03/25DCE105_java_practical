import java.util.Scanner;
public class Driver2 {
    public static void main(String[] args)
    {
        String[] logs = {
            "10:05 alice Hello there",
            "10:06 bob",
            "10:07 charlie HELLO everyone",
            "10:08 david Good morning"
        };
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter search keyword: ");
        String keyword = sc.next();
        int matches=0;
        StringBuilder report = new StringBuilder();
        for(String line : logs)
        {
            String[] parts = line.split(" ", 3);
            if(parts.length < 3)
            {
                continue;
            }
            String time = parts[0];
            String user = parts[1];
            String message = parts[2];
            if(ChatFilter.containsKeyword(message, keyword))
            {
                matches++;
                report.append(time).append(" ").append(user).append(": ").append(message).append("\n");
            }
        }
        System.out.println("Matches: " + matches);
        if(matches>0)
        {
            System.out.println(report.toString());
        }
        sc.close();
    }
}
