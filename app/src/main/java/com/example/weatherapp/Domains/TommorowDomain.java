package com.example.weatherapp.Domains;

public class TommorowDomain {
    private  String day;
    private String picPath;
    private String status;
    private int highTemp;
    private int lowTemp;

    public TommorowDomain(String day,String picPath, String status,  int highTemp ,int lowTemp) {
        this.day = day;
        this.lowTemp = lowTemp;
        this.highTemp = highTemp;
        this.status = status;
        this.picPath = picPath;
    }

    public String getDay() {
        return day;
    }

    public void setDay(String day) {
        this.day = day;
    }

    public String getPicPath() {
        return picPath;
    }

    public void setPicPath(String picPath) {
        this.picPath = picPath;
    }

    public int getHighTemp() {
        return highTemp;
    }

    public void setHighTemp(int highTemp) {
        this.highTemp = highTemp;
    }

    public int getLowTemp() {
        return lowTemp;
    }

    public void setLowTemp(int lowTemp) {
        this.lowTemp = lowTemp;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
