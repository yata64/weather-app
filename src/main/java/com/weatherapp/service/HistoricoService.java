package com.weatherapp.service;

import java.io.IOException;
import java.time.LocalDateTime;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.time.format.DateTimeFormatter;


public class HistoricoService {
    private static final String FILE_PATH = "historico_clima.txt";

    public void salvarNoHistorico(String cidade, double temperatura, String descricao) {
        LocalDateTime agora = LocalDateTime.now();
        DateTimeFormatter formatado = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        String dataFormatada = agora.format(formatado);


        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            String registro = String.format("%s | Cidade: %s | Temp: %.1f°C | Descrição: %s%n", dataFormatada, cidade, temperatura, descricao);
            writer.write(registro);
        } catch (IOException e) {
            System.err.println("Erro ao salvar no histórico: " + e.getMessage());
        }
    }
}
   
