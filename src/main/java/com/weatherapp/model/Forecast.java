package com.weatherapp.model;

import java.time.LocalDateTime;

public class Forecast extends WeatherBase {
    private LocalDateTime dataHora;

    public Forecast(double temperatura, String descricao, LocalDateTime dataHora) {
        super(temperatura, descricao);
        this.dataHora = dataHora;
    }

    public LocalDateTime getDataHora(){
        return dataHora;
    }

    @Override
    public String toString(){
        return "Data e Hora: " + this.dataHora + "\n" +
               "Temperatura: " + this.getTemperatura() + "\n" + 
               "Descrição: " + this.getDescricao() + "\n";
    }
}
