package com.dmaister;

import com.dmaister.api.WeatherApiService;
import com.dmaister.model.Day;
import com.dmaister.model.ForecastDay;
import com.dmaister.model.ForecastResponse;
import retrofit2.Call;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class WeatherApp {

    private static final String BASE_URL = "https://api.weatherapi.com/v1/";
    private static final List<String> CITIES = Arrays.asList("Chisinau", "Madrid", "Kyiv", "Amsterdam");

    public static void main(String[] args) {
        String apiKey = "YOUR API KEY";

        // Setup Retrofit
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        WeatherApiService service = retrofit.create(WeatherApiService.class);

        // Print table header
        String forecastDate = "";

        // Use a StringBuilder to build the table content before printing.
        StringBuilder tableContent = new StringBuilder();
        tableContent.append(String.format("%-15s | %-15s | %-15s | %-12s | %-18s | %-15s%n",
                "City", "Min Temp (°C)", "Max Temp (°C)", "Humidity (%)", "Wind Speed (kph)", "Wind Direction"));
        tableContent.append("----------------|-----------------|-----------------|--------------|--------------------|-----------------\n");

        // Fetch and process data for each city
        for (String city : CITIES) {
            try {
                // We request 2 days to ensure we get the 'next day' forecast.
                Call<ForecastResponse> call = service.getForecast(apiKey, city, 2);
                Response<ForecastResponse> response = call.execute();

                if (response.isSuccessful() && response.body() != null) {
                    List<ForecastDay> forecastDays = response.body().getForecast().getForecastday();
                    if (forecastDays != null && forecastDays.size() > 1) {
                        ForecastDay nextDayForecast = forecastDays.get(1);
                        Day dayData = nextDayForecast.getDay();

                        // Set the forecast date from the first city's data
                        if (forecastDate.isEmpty()) {
                            forecastDate = nextDayForecast.getDate();
                        }

                        tableContent.append(String.format("%-15s | %-15.1f | %-15.1f | %-12.0f | %-18.1f | %-15s%n",
                                city,
                                dayData.getMinTempC(),
                                dayData.getMaxTempC(),
                                dayData.getAvgHumidity(),
                                dayData.getMaxWindKph(),
                                dayData.getWindDir()));
                    }
                } else {
                    tableContent.append(String.format("%-15s | Error fetching data: %s%n", city, response.message()));
                }
            } catch (IOException e) {
                tableContent.append(String.format("%-15s | Network Error: %s%n", city, e.getMessage()));
            }
        }

        // Print the final output
        System.out.println("Weather Forecast for: " + forecastDate + "\n");
        System.out.println(tableContent);
    }
}