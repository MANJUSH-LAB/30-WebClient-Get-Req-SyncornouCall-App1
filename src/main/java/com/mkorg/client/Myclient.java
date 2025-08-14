package com.mkorg.client;

import java.util.concurrent.Flow.Subscriber;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import reactor.core.Disposable;
import reactor.core.publisher.Mono;

import com.mkorg.response.CurrencyResponse;

@Component
public class Myclient {

	public void invokeRest(String from, String to) {

		String url = "https://demo/{from}/{to}";

		WebClient webClient = WebClient.builder().baseUrl(url).build();

//		Mono<String> response = webClient.get().uri(
//				uriBuilder -> uriBuilder.path("/your-endpoint")
//				.queryParam("from", from)
//				.queryParam("to", to).build())
//				.retrieve().bodyToMono(String.class);
		System.out.println("---------- API-Call------------");

		Mono<CurrencyResponse> response = webClient.get().uri(
				uriBuilder -> uriBuilder.path("/your-endpoint")
				.queryParam("from", from)
				.queryParam("to", to).build())
				.retrieve().bodyToMono(CurrencyResponse.class);
		CurrencyResponse result = response.block(); // Blocking: use cautiously in reactive code

		System.out.println("---" + response + "----------");
		System.out.println("------------------ Completed----------");

	}
	
	
	//meth-2
	public void invokeRestApiAsync(String from, String to) {

		String url = "https://demo/{from}/{to}";
		System.out.println("---------- API-Call-STARTS-----------");

		WebClient webClient = WebClient.builder().baseUrl(url).build();

		
		Disposable response = webClient.get().uri(
				uriBuilder -> uriBuilder.path("/your-endpoint")
				.queryParam("from", from)
				.queryParam("to", to).build())
				.retrieve().bodyToMono(CurrencyResponse.class)
		.subscribe(Myclient::handleResponse);
	//	CurrencyResponse result = response.block(); // Blocking: use cautiously in reactive code
		
		System.out.println("------------------ Completed----------");

	}
	
	//--------------M3-Handling response---------------------
	public static void handleResponse(CurrencyResponse response) {
		
		System.out.println(response);
		
		
		
		
	}
	
	
	
	}

	
	
	


