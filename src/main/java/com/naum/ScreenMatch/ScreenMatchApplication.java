package com.naum.ScreenMatch;

import com.naum.ScreenMatch.modelos.DadosSeries;
import com.naum.ScreenMatch.servicos.ConsumoApi;
import com.naum.ScreenMatch.servicos.ConverteDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class ScreenMatchApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ScreenMatchApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Busque por um título: ");
		String busca = scanner.nextLine();

		busca = busca.replace(" ", "+").toLowerCase();

		ConsumoApi consumoApi = new ConsumoApi();
		String dadosJson = consumoApi.obterDados("https://www.omdbapi.com/?t=%s&apikey=bd672da".formatted(busca));

		ConverteDados conversor = new ConverteDados();
		DadosSeries dadosSeries = conversor.obterDados(dadosJson, DadosSeries.class);

		System.out.println(dadosSeries);
	}
}
