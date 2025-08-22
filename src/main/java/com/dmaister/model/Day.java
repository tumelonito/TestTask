package com.dmaister.model;

import com.google.gson.annotations.SerializedName;

public class Day {
    @SerializedName("mintemp_c")
    private double minTempC;

    @SerializedName("maxtemp_c")
    private double maxTempC;

    @SerializedName("avghumidity")
    private double avgHumidity;

    @SerializedName("maxwind_kph")
    private double maxWindKph;

    @SerializedName("wind_dir")
    private String windDir;

    public double getMinTempC() { return minTempC; }
    public double getMaxTempC() { return maxTempC; }
    public double getAvgHumidity() { return avgHumidity; }
    public double getMaxWindKph() { return maxWindKph; }
    public String getWindDir() { return windDir; }
}