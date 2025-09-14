package director;

import product.Car;
import builder.ManualBuilder;
import product.Manual;

public class Director {
    public Car buildSportsCar() {
        return new Car.Builder()
                .seats(2)
                .engine("V8 Turbo")
                .gps(true)
                .tripComputer(true)
                .build();
    }

    public Car buildSUV() {
        return new Car.Builder()
                .seats(7)
                .engine("Diesel V6")
                .gps(true)
                .tripComputer(false)
                .build();
    }

    public Manual buildSportsCarManual() {
        return new ManualBuilder()
                .seats(2)
                .engine("V8 Turbo")
                .gps(true)
                .tripComputer(true)
                .build();
    }
}
