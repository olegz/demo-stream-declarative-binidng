package com.example;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.boot.WebApplicationType;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.cloud.stream.binder.test.OutputDestination;
import org.springframework.cloud.stream.binder.test.TestChannelBinderConfiguration;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.messaging.Message;

class DemoStreamDeclarativeBinidngApplicationTests {

	@Test
	void produceEmitsNumbers() {
		try (ConfigurableApplicationContext context = new SpringApplicationBuilder(
				TestChannelBinderConfiguration.getCompleteConfiguration(DemoStreamDeclarativeBinidngApplication.class))
				.web(WebApplicationType.NONE)
				.run("--spring.cloud.function.definition=produce",
						"--spring.cloud.stream.bindings.produce-out-0.destination=numbers",
						"--spring.cloud.stream.poller.fixed-delay=100")) {
			OutputDestination output = context.getBean(OutputDestination.class);
			Message<byte[]> message = output.receive(5000, "numbers");
			assertThat(message).isNotNull();
			assertThat(new String(message.getPayload())).matches("\\d+");
		}
	}

}
