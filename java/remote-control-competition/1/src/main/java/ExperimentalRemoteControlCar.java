public class ExperimentalRemoteControlCar implements RemoteControlCar {
    
    private int metters = 0;

    public void drive() {
        this.metters = this.metters + 20;
    }

    public int getDistanceTravelled() {
        return this.metters;
    }
}
