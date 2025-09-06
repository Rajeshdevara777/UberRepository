package com.example.uber.Model;

public class PriceEstimate {

    private String product_id;
    private String display_name;
    private String estimate;
    private float surge_multiplier;
    private int duration;
    private float distance;

    public String getProduct_id() {
        return product_id;
    }

    public void setProduct_id(String product_id) {
        this.product_id = product_id;
    }

    public String getDisplay_name() {
        return display_name;
    }

    public void setDisplay_name(String display_name) {
        this.display_name = display_name;
    }

    public String getEstimate() {
        return estimate;
    }

    public void setEstimate(String estimate) {
        this.estimate = estimate;
    }

    public float getSurge_multiplier() {
        return surge_multiplier;
    }

    public void setSurge_multiplier(float surge_multiplier) {
        this.surge_multiplier = surge_multiplier;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public float getDistance() {
        return distance;
    }

    public void setDistance(float distance) {
        this.distance = distance;
    }
}
