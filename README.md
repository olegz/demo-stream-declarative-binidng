# demo-stream-declarative-binding

Spring Cloud Stream demo using declarative (function-based) binding with the RabbitMQ binder.

- `produce` emits an incrementing number every second to the `numbers` destination.
- `consume` receives from `numbers` and logs the upper-cased value.

## Run

Requires Java 17 and a RabbitMQ broker on `localhost:5672` (see `spring.rabbitmq.*` in `application.yaml`):

    docker run -p 5672:5672 rabbitmq:3
    ./mvnw spring-boot:run

## Test

Tests use the Spring Cloud Stream test binder and do not need RabbitMQ:

    ./mvnw test
