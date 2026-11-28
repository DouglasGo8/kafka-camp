package kafka.camp.message.filter.messaging.producer;

import lombok.NoArgsConstructor;
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.model.dataformat.JsonLibrary;
import org.springframework.stereotype.Component;
import kafka.camp.message.filter.service.CarLocationGenerator;

@Component
@NoArgsConstructor
public class CarLocationProducer extends RouteBuilder {
  @Override
  public void configure() {


    from("{{app.timer-endpoint}}")
            .transform(method(CarLocationGenerator.class))
            .split(body()).streaming()
              .marshal().json(JsonLibrary.Jackson)
              .to("{{app.kafka-endpoint}}")
            .end();

  }
}
