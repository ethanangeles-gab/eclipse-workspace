package Vehicles;

public class Main {
    public static void main(String[] args){
        startAndStopEngine(new Car());
        startAndStopEngine(new Motorcycle());
    }

    static void startAndStopEngine(Vehicle vehicle) {
        vehicle.startEngine();
        vehicle.stopEngine();
    }
}
