import java.util.Arrays;

class BirdWatcher {
    private final int[] birdsPerDay;

    public BirdWatcher(int[] birdsPerDay) {
        this.birdsPerDay = birdsPerDay.clone();
    }

    public static int[] getLastWeek() {
        int[] birdsSeen = {0, 2, 5, 3, 7, 8, 4};
        return birdsSeen;
    }

    public int getToday() {
        int arrayLength = this.birdsPerDay.length;
        return this.birdsPerDay[arrayLength -1];
    }

    public void incrementTodaysCount() {
        int arrayLength = this.birdsPerDay.length;
        this.birdsPerDay[arrayLength -1] = this.birdsPerDay[arrayLength -1] +1;
    }

    public boolean hasDayWithoutBirds() {
        int arrayLength = this.birdsPerDay.length;
        boolean result = false;
        for(int i = 0; i < arrayLength; i++) {
            int count = this.birdsPerDay[i];
            if(count == 0) {
                result = true;
            }
        }
        return result;
    }

    public int getCountForFirstDays(int numberOfDays) {
        int[] birdsCount = Arrays.copyOfRange(this.birdsPerDay, 0, numberOfDays);
        int result = 0;
        for(int i = 0; i < birdsCount.length; i++){
            result = result + birdsCount[i];
        }
        return result;
    }

    public int getBusyDays() {
        int result = 0;
        for(int i = 0; i < birdsPerDay.length; i++){
            if(birdsPerDay[i] >= 5) {
                result = result +1;
            }
        }
        return result;
    }
}
