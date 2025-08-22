package com.dmaister.model;

import com.google.gson.annotations.SerializedName;

public class ForecastDay {
    @SerializedName("date")
    private String date;

    @SerializedName("day")
    private Day day;

    public String getDate() { return date; }
    public Day getDay() { return day; }
}