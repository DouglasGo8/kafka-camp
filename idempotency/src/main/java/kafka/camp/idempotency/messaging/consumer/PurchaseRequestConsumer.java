package kafka.camp.idempotency.messaging.consumer;

import lombok.NoArgsConstructor;
import org.apache.camel.LoggingLevel;
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.model.dataformat.JsonLibrary;
import org.springframework.stereotype.Component;
import kafka.camp.idempotency.model.PurchaseRequest;

@Component
@NoArgsConstructor
public class PurchaseRequestConsumer extends RouteBuilder {

  @Override
  public void configure() {

    // In session lesson, was suggested the Caffeine Cache usage, but Camel solves the Idempotency pattern
    // just using a property enable-idempotency = true
    // For Apache Camel there as whole section detailing this internal Mechanism
    // https://camel.apache.org/camel-kafka-connector/4.14.x/user-guide/idempotency.html
    from("{{app.kafka-endpoint}}")
      .routeId("PurchaseRequestConsumerRouteId")
      .log(LoggingLevel.INFO, "Message received from Kafka : ${body}-${threadName}")
      .log(LoggingLevel.INFO, "    on the topic ${headers[kafka.TOPIC]}")
      .log(LoggingLevel.INFO, "    on the partition ${headers[kafka.PARTITION]}")
      .log(LoggingLevel.INFO, "    with the offset ${headers[kafka.OFFSET]}")
      .log(LoggingLevel.INFO, "    with the key ${headers[kafka.KEY]}")
      .unmarshal()
      .json(JsonLibrary.Jackson, PurchaseRequest.class)
      .log("Transformed Kafka Message in CarLocation Bean on CgCarLocationAll Received :: ${body}")
            .end();
  }

}
