public interface Switchable {
    void on();
    void off();
    default void toggle(boolean currentState)
    {
        if(currentState)
        {
            off();
        }
        else
        {
            on();
        }
    }
}
