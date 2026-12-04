public class Lasagna {
    private static int lasagnaTime = 40; 
    private static int layerTime = 2;
    // TODO: define the 'expectedMinutesInOven()' method

    public int expectedMinutesInOven(){
        return lasagnaTime;
    }

    // TODO: define the 'remainingMinutesInOven()' method

    public int remainingMinutesInOven(int timePassed){
        return expectedMinutesInOven() - timePassed;
    }

    // TODO: define the 'preparationTimeInMinutes()' method

    public int preparationTimeInMinutes(int layers ){
        return layers * layerTime; 
    }
        
    // TODO: define the 'totalTimeInMinutes()' method

    public int totalTimeInMinutes(int layers, int timePassed){
        return preparationTimeInMinutes(layers) + timePassed;
    }
}
