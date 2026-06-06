package com.weatherapp.service;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.weatherapp.model.Forecast;
import com.weatherapp.model.Weather;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class WeatherService {

    private static final String API_KEY = "bbaea1ddf5529027e3bd62a4ce0e80e8";
    private static final String URL = "https://api.openweathermap.org/data/2.5/weather";
    private static final String URL_FORECAST = "https://api.openweathermap.org/data/2.5/forecast";

    public Weather buscarClima(String cidade) throws Exception {
        String cidadeCodificada = URLEncoder.encode(cidade, StandardCharsets.UTF_8);
        String urlCompleta = URL + "?q=" + cidadeCodificada
                + "&appid=" + API_KEY
                + "&units=metric"
                + "&lang=pt_br";

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(urlCompleta))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new Exception("Erro ao buscar clima. Status: " + response.statusCode());
        }

        return parseJson(response.body());
    }

    public List<Forecast> buscarPrevisao(String cidade) throws Exception {
        String cidadeCodificada = URLEncoder.encode(cidade, StandardCharsets.UTF_8);
        String urlCompleta = URL_FORECAST + "?q=" + cidadeCodificada
                + "&appid=" + API_KEY
                + "&units=metric"
                + "&lang=pt_br";

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(urlCompleta))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new Exception("Erro ao buscar previsão. Status: " + response.statusCode());
        }

        return parseForecastJson(response.body());
    }

    private Weather parseJson(String json) {
        JsonObject obj = JsonParser.parseString(json).getAsJsonObject();
        String cidade = obj.get("name").getAsString();
        double temperatura = obj.getAsJsonObject("main").get("temp").getAsDouble();
        double sensacao = obj.getAsJsonObject("main").get("feels_like").getAsDouble();
        int umidade = obj.getAsJsonObject("main").get("humidity").getAsInt();
        String descricao = obj.getAsJsonArray("weather")
                .get(0).getAsJsonObject()
                .get("description").getAsString();
        return new Weather(temperatura, descricao, cidade, sensacao, umidade);
    }

    private List<Forecast> parseForecastJson(String json) {
        List<Forecast> previsoes = new ArrayList<>();
        
        JsonObject obj = JsonParser.parseString(json).getAsJsonObject();
        JsonArray lista = obj.getAsJsonArray("list");

        for (int i = 0; i < lista.size(); i++){
            JsonObject item = lista.get(i).getAsJsonObject();

            double temperatura = item.getAsJsonObject("main").get("temp").getAsDouble();
            String descricao = item.getAsJsonArray("weather")
                .get(0).getAsJsonObject()
                .get("description").getAsString();

            String dtTxt = item.get("dt_txt").getAsString();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime dataHora = LocalDateTime.parse(dtTxt, formatter);
            previsoes.add(new Forecast(temperatura, descricao, dataHora));
        }
        return previsoes;
    }
}