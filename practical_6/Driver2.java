public class Driver2 {
    static class UrgentEmailNotifier implements Notifier, Urgent{
        @Override 
        public void send(String message)
        {
            System.out.println("[URGENT EMAIL] " + message);
        }
    }
    public static void main(String[] args) {
        Notifier smsNotifier = msg -> System.out.println("[SMS] " + msg);
        Notifier emailNotifier = msg -> System.out.println("[EMAIL] " + msg);
        Notifier urgentNotifier = new UrgentEmailNotifier();
        Notifier[] notifiers = {smsNotifier, emailNotifier, urgentNotifier};
        String alert = "Server CPU usage exceeded 90%!";
        System.out.println("--- Broadcasting Notifications ---");
        for(Notifier n : notifiers)
        {
            if(n instanceof Urgent)
            {
                n.send(alert);
                n.send(alert);
            }
            else
            {
                n.send(alert);
            }
        }
    }
}
