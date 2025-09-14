package builder;

import product.Manual;

public class ManualBuilder {
    private final StringBuilder manualText = new StringBuilder();

    public ManualBuilder seats(int number) {
        manualText.append("This car has ").append(number).append(" seats.\n");
        return this;
    }

    public ManualBuilder engine(String engine) {
        manualText.append("Engine type: ").append(engine).append("\n");
        return this;
    }

    public ManualBuilder gps(boolean gps) {
        manualText.append("GPS: ").append(gps ? "Yes" : "No").append("\n");
        return this;
    }

    public ManualBuilder tripComputer(boolean tripComputer) {
        manualText.append("Trip computer: ").append(tripComputer ? "Included" : "Not included").append("\n");
        return this;
    }

    public Manual build() {
        return new Manual(manualText.toString());
    }
}
