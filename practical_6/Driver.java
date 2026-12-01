public class Driver {
    public static void main(String[] args) {
        Switchable[] devices = {new Fan(), new Light()};
        System.out.println("--- Toggling Switchables ---");
        for(Switchable dev : devices)
        {
            dev.toggle(false);
            dev.toggle(true);
        }
        DeviceSchedule daytimeSchedule = new DeviceSchedule() {
            @Override 
            public boolean maySwitchOn(Switchable device, int hour)
            {
                return hour >= 6 && hour <= 22;
            }
        };
        DeviceSchedule nightSchedule = (device, hour) -> (hour >= 20 || hour <= 4);
        int currentHour = 21;
        System.out.println("\n--- Testing Schedules at Hour " + currentHour + " ---");
        System.out.println("Daytime rule allows Fan: " + daytimeSchedule.maySwitchOn(devices[0], currentHour));
        System.out.println("Night rule allows Light: " + nightSchedule.maySwitchOn(devices[1], currentHour));
    }
}
