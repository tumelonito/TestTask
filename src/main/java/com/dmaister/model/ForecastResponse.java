package com.dmaister.model;

import com.google.gson.annotations.SerializedName;

public class ForecastResponse {
    @SerializedName("forecast")
    private Forecast forecast;

    public Forecast getForecast() { return forecast; }
}