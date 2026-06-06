package com.weatherapp.model;

public abstract class WeatherBase {
    private double temperatura;
    private String descricao;

    public WeatherBase(double temperatura, String descricao){
        this.temperatura = temperatura;
        this.descricao = descricao;
    }

    public double getTemperatura(){
        return temperatura;
    }

    public String getDescricao(){
        return descricao;
    }
}
