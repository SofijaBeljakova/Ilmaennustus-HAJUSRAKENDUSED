package ilmaennustus;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import org.json.JSONArray;
import org.json.JSONObject;

public class Ilmaennustus {

    private static final String URL =
            "https://api.met.no/weatherapi/locationforecast/2.0/compact?lat=59.437&lon=24.7536";

    private static final String USER_AGENT = "TallinnWeatherApp/1.0 namesurname@egmail.com";

    public static void main(String[] args) {
        try {
            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(URL))
                    .header("User-Agent", USER_AGENT)
                    .header("Accept", "application/json")
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                System.out.println("Error HTTP: " + response.statusCode());
                System.out.println("Body: " + response.body());
                return;
            }

            JSONObject root = new JSONObject(response.body());
            JSONArray timeseries = root.getJSONObject("properties").getJSONArray("timeseries");

          
            for (int i = 0; i < timeseries.length(); i++) {
                System.out.println(time(timeseries, i) + " " + temp(timeseries, i) + "C");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static String time(JSONArray timeseries, int i) {
        return timeseries.getJSONObject(i).getString("time");
    }

    private static double temp(JSONArray timeseries, int i) {
        return timeseries.getJSONObject(i)
                .getJSONObject("data")
                .getJSONObject("instant")
                .getJSONObject("details")
                .getDouble("air_temperature");
    }
}
