package backend;

import java.util.ArrayList;
import java.util.List;

public class ExoplanetData {

    public static List<Exoplanet> getPlanets() {
        List<Exoplanet> planets = new ArrayList<>();
        planets.add(new Exoplanet("Proxima Centauri b", 4.24));
        planets.add(new Exoplanet("TRAPPIST-1e", 39.5));
        planets.add(new Exoplanet("TRAPPIST-1f", 39.5));
        planets.add(new Exoplanet("TRAPPIST-1g", 39.5));
        planets.add(new Exoplanet("LHS 1140 b", 40.0));
        planets.add(new Exoplanet("Kepler-22b", 620));
        planets.add(new Exoplanet("Kepler-452b", 1400));
        planets.add(new Exoplanet("HD 219134 b", 21.25));
        planets.add(new Exoplanet("HD 219134 c", 21.25));
        planets.add(new Exoplanet("Kepler-186f", 490));
        planets.add(new Exoplanet("GJ 667 Cc", 23.6));
        planets.add(new Exoplanet("GJ 667 Ce", 23.6));
        planets.add(new Exoplanet("Kepler-438b", 640));
        planets.add(new Exoplanet("Kepler-442b", 1200));
        planets.add(new Exoplanet("Ross 128 b", 11.0));
        planets.add(new Exoplanet("Wolf 1061 c", 13.8));
        planets.add(new Exoplanet("Tau Ceti e", 11.9));
        planets.add(new Exoplanet("Tau Ceti f", 11.9));
        planets.add(new Exoplanet("Kapteyn b", 12.8));
        planets.add(new Exoplanet("Kapteyn c", 12.8));
        planets.add(new Exoplanet("Kepler-62f", 1200));
        planets.add(new Exoplanet("Kepler-62e", 1200));
        planets.add(new Exoplanet("Kepler-69c", 2700));
        planets.add(new Exoplanet("Gliese 581 d", 20.3));
        planets.add(new Exoplanet("Gliese 581 g", 20.3));
        planets.add(new Exoplanet("HD 40307 g", 42.0));
        planets.add(new Exoplanet("HD 40307 f", 42.0));
        planets.add(new Exoplanet("Kepler-20 e", 950));
        planets.add(new Exoplanet("Kepler-20 f", 950));
        planets.add(new Exoplanet("Kepler-11 f", 2000));
        return planets;
    }
}
