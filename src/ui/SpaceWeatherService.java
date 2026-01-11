package ui;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class SpaceWeatherService {

    public static double fetchKP() {
        try {
            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://services.swpc.noaa.gov/products/noaa-planetary-k-index.json"))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            String body = response.body();

            // Example returned format:
            // [["time","kp_index"],["2024-12-01T00:00Z","3.33"],["2024-12-01T03:00Z","4.00"], ...]

            // Find last KP value manually without JSON libs
            int lastQuote = body.lastIndexOf("\"");
            int prevQuote = body.lastIndexOf("\"", lastQuote - 1);

            String kpString = body.substring(prevQuote + 1, lastQuote);
            return Double.parseDouble(kpString);

        } catch (Exception e) {
            System.out.println("SPACE WEATHER ERROR:");
            e.printStackTrace();
            return 0.0;
        }
    }
}
