class NeedForSpeed {
    int speed = 0;
    int batteryDrain = 0;
    int battery = 100;
    int metters = 0;
    private final static int nitroSpeed = 50;
    private final static int nitroDrain = 4;
    
    NeedForSpeed(int speed, int batteryDrain) {
        this.speed = speed;
        this.batteryDrain = batteryDrain;
    }

    public boolean batteryDrained() {
        return this.battery < this.batteryDrain;
    }

    public int distanceDriven() {
        return this.metters;
    }

    public void drive() {
        if(this.battery < this.batteryDrain) return;
        this.metters = this.metters + this.speed;
        this.battery = this.battery - this.batteryDrain;
    }

    public static NeedForSpeed nitro() {
        return new NeedForSpeed(nitroSpeed, nitroDrain);
    }
}

class RaceTrack {
    private int distance = 0;
    
    RaceTrack(int distance) {
        this.distance = distance;
    }

    public boolean canFinishRace(NeedForSpeed car) {
        int restOfMetters = this.distance - car.metters;
        double steps = Math.ceil((double) restOfMetters / car.speed);
        double capacity = steps * car.batteryDrain;
        return car.battery >= capacity;
    }
}
