package backend;

public class Exoplanet {
    private String name;
    private double distance; // in light-years

    public Exoplanet(String name, double distance) {
        this.name = name;
        this.distance = distance;
    }

    public String getName() {
        return name;
    }

    public double getDistance() {
        return distance;
    }

    @Override
    public String toString() {
        return name + " (" + distance + " ly)";
    }
}
