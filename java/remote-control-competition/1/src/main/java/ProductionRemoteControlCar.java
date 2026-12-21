class ProductionRemoteControlCar implements RemoteControlCar, Comparable<ProductionRemoteControlCar> {

    private int metters = 0;
    private int victories = 0;

    public void drive() {
        this.metters = this.metters + 10;
    }

    public int getDistanceTravelled() {
        return this.metters;
    }

    public int getNumberOfVictories() {
        return this.victories;
    }

    public void setNumberOfVictories(int numberOfVictories) {
        this.victories = this.victories + numberOfVictories;
    }

    @Override
    public int compareTo(ProductionRemoteControlCar other) {
        return Integer.compare(other.getNumberOfVictories(), this.victories);
    }
}
