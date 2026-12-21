public class CarsAssemble {

    private double productionRateLost(double speed) {
        if (speed > 0 && speed < 5){
            return 1;
        } else if (speed > 4 && speed < 9) {
            return 0.9;
        } else if (speed == 9) {
            return 0.8;
        } else {
            return 0.77;
        }
    }

    public double productionRatePerHour(int speed) {
        double production = speed * 221;
        double productionRateLost = productionRateLost(speed);

        return production * productionRateLost;
    }

    public int workingItemsPerMinute(int speed) {
        double doubleResult = productionRatePerHour(speed) / 60;
        return (int) doubleResult;
    }
}
