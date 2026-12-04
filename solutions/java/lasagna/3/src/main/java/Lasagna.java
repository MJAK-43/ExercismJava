public class Lasagna {
    private static final int EXPECTED_OVEN_TIME_IN_MINUTES = 40;
    private static final int PREPARATION_TIME_PER_LAYER_IN_MINUTES = 2;

    // TODO: define the 'expectedMinutesInOven()' method

    public int expectedMinutesInOven(){
        return EXPECTED_OVEN_TIME_IN_MINUTES;
    }

    // TODO: define the 'remainingMinutesInOven()' method

    public int remainingMinutesInOven(int elapsedMinutes) {
    return expectedMinutesInOven() - elapsedMinutes;
}

    // TODO: define the 'preparationTimeInMinutes()' method

    public int preparationTimeInMinutes(int numberOfLayers) {
    return numberOfLayers * PREPARATION_TIME_PER_LAYER_IN_MINUTES;
}
        
    // TODO: define the 'totalTimeInMinutes()' method

    public int totalTimeInMinutes(int numberOfLayers, int elapsedMinutes){
        return preparationTimeInMinutes(numberOfLayers) + elapsedMinutes;
    }
}
