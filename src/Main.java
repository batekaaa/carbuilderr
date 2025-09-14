import director.Director;
import product.Car;
import product.Manual;

public class Main {
    public static void main(String[] args) {
        Director director = new Director();

        Car sportsCar = director.buildSportsCar();
        Manual sportsCarManual = director.buildSportsCarManual();

        System.out.println(sportsCar);
        System.out.println(sportsCarManual);

        Car suv = director.buildSUV();
        System.out.println(suv);
    }
}
