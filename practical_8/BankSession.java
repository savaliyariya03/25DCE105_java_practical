public class BankSession implements AutoCloseable {
    private final String sessionUser;
    public BankSession(String sessionUser) 
    {
        this.sessionUser = sessionUser;
        System.out.println("[SESSION OPENED] Connected session for " + sessionUser);
    }
    @Override
    public void close() 
    {
        System.out.println("[SESSION CLOSED] Safe audit log closed for " + sessionUser);
    }
}