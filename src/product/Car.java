package product;

public class Car {
    private final int seats;
    private final String engine;
    private final boolean hasGPS;
    private final boolean hasTripComputer;

    private Car(int seats, String engine, boolean gps, boolean tripComputer) {
        this.seats = seats;
        this.engine = engine;
        this.hasGPS = gps;
        this.hasTripComputer = tripComputer;
    }

    @Override
    public String toString() {
        return String.format("Car [Seats=%d, Engine=%s, GPS=%b, TripComputer=%b]",
                seats, engine, hasGPS, hasTripComputer);
    }

    // Вложенный Builder
    public static class Builder {
        private int seats;
        private String engine;
        private boolean hasGPS;
        private boolean hasTripComputer;

        public Builder seats(int seats) {
            this.seats = seats;
            return this;
        }

        public Builder engine(String engine) {
            this.engine = engine;
            return this;
        }

        public Builder gps(boolean gps) {
            this.hasGPS = gps;
            return this;
        }

        public Builder tripComputer(boolean tripComputer) {
            this.hasTripComputer = tripComputer;
            return this;
        }

        public Car build() {
            validate();
            return new Car(seats, engine, hasGPS, hasTripComputer);
        }

        private void validate() {
            if (engine == null || engine.isBlank()) {
                throw new IllegalArgumentException("Engine must be specified");
            }
            if (seats <= 0) {
                throw new IllegalArgumentException("Seats must be greater than 0");
            }
        }
    }
}
