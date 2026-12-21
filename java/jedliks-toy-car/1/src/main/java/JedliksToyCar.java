public class JedliksToyCar {

    private int metters = 0;
    private int battery = 100;
    
    public static JedliksToyCar buy() {
        return new JedliksToyCar();
    }

    public String distanceDisplay() {
        return "Driven " + String.valueOf(this.metters) + " meters";
    }

    public String batteryDisplay() {
        if(this.battery == 0) {
            return "Battery empty";
        }
        return "Battery at " + String.valueOf(this.battery) + "%";
    }

    public void drive() {
        if(this.battery == 0) return;
        this.metters = this.metters +20;
        this.battery = this.battery - 1;
    }
}
