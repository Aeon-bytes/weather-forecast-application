package com.weatherforecast.dto;

public class WFResponse {
    private String result;

    public WFResponse(String result) {
        this.result = result;
    }

    public String getResult() {
        return result;
    }
}
