package com.example;

import java.time.Duration;
import java.util.function.Consumer;
import java.util.function.Supplier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import reactor.core.publisher.Flux;

@SpringBootApplication
public class DemoStreamDeclarativeBinidngApplication {

	private static final Logger logger = LoggerFactory.getLogger(DemoStreamDeclarativeBinidngApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(DemoStreamDeclarativeBinidngApplication.class, args);
	}

	@Bean
	public Consumer<String> consume() {
		return v -> logger.info("Received: {}", v.toUpperCase());
	}

	@Bean
	public Supplier<Flux<String>> produce() {
		return () -> Flux.interval(Duration.ofSeconds(1))
				.onBackpressureDrop(l -> logger.warn("Dropping {} due to backpressure", l))
				.doOnNext(l -> logger.info("Producing long {}", l))
				.map(String::valueOf)
				.doOnError(e -> logger.error("Error while producing", e))
				.retry();
	}

}
