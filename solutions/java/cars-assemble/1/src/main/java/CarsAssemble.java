public class CarsAssemble {
    private static final int CARS_PRODUCED_PER_HOUR = 221, MINUTES_PER_HOUR = 60;
    
    public double productionRatePerHour(int speed) {
      return (CARS_PRODUCED_PER_HOUR * speed) * successRate(speed); 
    }
    public int workingItemsPerMinute(int speed) {
        return (int) (productionRatePerHour(speed) / MINUTES_PER_HOUR) ;
    }

    private double successRate(int speed){
        switch (speed) {
            case 1,2,3,4:
                return 1.0 ; 
            case 5,6,7,8:
                return 0.9; 
            case 9:
                return 0.8; 
            case 10:
                return 0.77; 
             default:
                return 0.0;
        }
    }
}
