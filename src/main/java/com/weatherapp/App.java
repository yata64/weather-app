package com.weatherapp;

import com.weatherapp.model.Forecast;
import com.weatherapp.model.Weather;
import com.weatherapp.service.WeatherService;
import com.weatherapp.service.HistoricoService;

import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        WeatherService service = new WeatherService();
        HistoricoService historico = new HistoricoService();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println("         BEM-VINDO AO CLIMA     ");
        System.out.println("=================================");

        while (true) {
            System.out.print("\nDigite o nome da cidade (ou 'sair' para encerrar): \n");
            String cidade = scanner.nextLine().trim();

            if (cidade.equalsIgnoreCase("sair")) {
                System.out.println("Encerrando... Até logo!");
                break;
            }

            if (cidade.isEmpty()) {
                System.out.println("Por favor, digite o nome de uma cidade.");
                continue;
            }

            System.out.println("O que deseja ver ?");
            System.out.println("1. Clima Atual");
            System.out.println("2. Previsão 5 dias\n");
            
            System.out.print("Digite a opção desejada: ");
            int opcao = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcao) {
                case 1:
                    try {
                        Weather clima = service.buscarClima(cidade);
                        System.out.println("\n---------------------------------");
                        System.out.println(clima);
                        System.out.println("---------------------------------");
                        historico.salvarNoHistorico(cidade, clima.getTemperatura(), clima.getDescricao());
                    } catch (Exception e) {
                        System.out.println("Erro ao buscar o clima atual: " + e.getMessage());
                    }
                    break;

                case 2:
                    try {
                        List<Forecast> previsoes = service.buscarPrevisao(cidade);

                        System.out.println("\n---------------------------------");
                        System.out.println("Previsões para os próximos 5 dias:");

                        for (Forecast dia : previsoes) {
                            System.out.println(dia);
                        }
                        System.out.println("---------------------------------");
                        historico.salvarNoHistorico(cidade, previsoes.get(0).getTemperatura(), previsoes.get(0).getDescricao());
                        
                    } catch (Exception e) {
                        System.out.println("Erro ao buscar a previsão: " + e.getMessage());
                    } 
                    break; 

                default:
                    System.out.println("Opção inválida. Digite 1 ou 2.");
                    break;
            }    
        }

        scanner.close();
    }
}