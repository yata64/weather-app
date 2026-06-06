package com.weatherapp.model;

public class Weather extends WeatherBase {
    private String cidade;
    private double sensacaoTermica;
    private int umidade;

    public Weather(double temperatura, String descricao, String cidade, double sensacaoTermica, int umidade) {
        super(temperatura, descricao);
        this.cidade = cidade;
        this.sensacaoTermica = sensacaoTermica;
        this.umidade = umidade;
    }

    public String getCidade() {
        return cidade;
    }

    public double getSensacaoTermica() {
        return sensacaoTermica;
    }

    public int getUmidade() {
        return umidade;
    }

    @Override
    public String toString(){
        return "Cidade: " + this.cidade + "\n" +
                "Temperatura: " + this.getTemperatura() + "\n" +
                "Sensacao Termica: " + this.sensacaoTermica + "\n" +
                "Umidade: " + this.umidade + "\n" +
                "Descricao: " + this.getDescricao() + "\n";
    }
}
