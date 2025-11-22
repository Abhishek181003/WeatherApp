package com.example.weatherapp.Domains;
public class Hourly {
    private String hours;
    private int temp;
    private String picPath;

    public String getHours() {
        return hours;
    }

    public void setHours(String hours) {
        this.hours = hours;
    }

    public int getTemp() {
        return temp;
    }

    public void setTemp(int temp) {
        this.temp = temp;
    }

    public String getPicPath() {
        return picPath;
    }

    public void setPicPath(String picPath) {
        this.picPath = picPath;
    }

    public Hourly(String hours, int temp, String picPath) {
        this.hours = hours;
        this.temp = temp;
        this.picPath = picPath;
    }
}
