
class BirdWatcher {
    private final int[] birdsPerDay;
    private static final int[] birdswatcher = {0, 2, 5, 3, 7, 8, 4};
    private static final int BUSY_DAY_THRESHOLD = 5;

    public BirdWatcher(int[] birdsPerDay) {
        this.birdsPerDay = birdsPerDay.clone();
    }

    public static int[] getLastWeek() {
        return birdswatcher;
    }

    public int getToday() {
        return birdsPerDay[birdsPerDay.length - 1];
    }

    public void incrementTodaysCount() {
        birdsPerDay[birdsPerDay.length - 1]++;
    }

    public boolean hasDayWithoutBirds() {
        for (int bird : birdsPerDay) {
            if(bird == 0){
                return true;
            }
        }
        return false;
    }

    public int getCountForFirstDays(int numberOfDays) {
            int totalBirds = 0;
            numberOfDays = (numberOfDays <= birdsPerDay.length ) ? numberOfDays : birdsPerDay.length; 
            for (int i = 0; i < numberOfDays ; i++ ){
               totalBirds += birdsPerDay[i];
        }
        return totalBirds;
    }

    public int getBusyDays() {
        int totalBusyDays = 0;
        for (int bird : birdsPerDay) {
            if(bird >= BUSY_DAY_THRESHOLD){
                totalBusyDays ++;
            }
        }
        return totalBusyDays;
    }
}
