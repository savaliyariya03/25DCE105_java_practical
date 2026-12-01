@FunctionalInterface 
public interface DeviceSchedule {
    boolean maySwitchOn(Switchable device, int hour);
}
