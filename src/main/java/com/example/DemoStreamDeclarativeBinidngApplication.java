package com.example;

import java.time.Duration;
import java.util.function.Consumer;
import java.util.function.Supplier;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.messaging.Message;

import reactor.core.publisher.Flux;

@SpringBootApplication
public class DemoStreamDeclarativeBinidngApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoStreamDeclarativeBinidngApplication.class, args);
	}
	
	@Bean
	public Consumer<String> consume() {
		return v -> System.out.println("FOO: " + v.toUpperCase());
	}

	@Bean
	public Supplier<Flux<String>> produce() {
		return () -> Flux.interval(Duration.ofSeconds(1)).map(String::valueOf)
				.doOnNext(l -> {
					System.out.println("Producing long " + l);
				})
				.onErrorContinue((x,y) -> {
					System.out.println("ERROR: " + y);
				});
	}

}
