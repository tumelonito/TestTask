package com.dmaister.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class Forecast {
    @SerializedName("forecastday")
    private List<ForecastDay> forecastday;

    public List<ForecastDay> getForecastday() { return forecastday; }
}
