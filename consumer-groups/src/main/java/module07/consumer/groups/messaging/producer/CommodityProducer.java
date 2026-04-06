package module07.consumer.groups.messaging.producer;

import lombok.NoArgsConstructor;
import org.apache.camel.LoggingLevel;
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.component.kafka.KafkaConstants;
import org.apache.camel.model.Constants;
import org.apache.camel.model.dataformat.JsonLibrary;
import org.springframework.stereotype.Component;
import module07.consumer.groups.service.CommodityService;

@Component
@NoArgsConstructor
public class CommodityProducer extends RouteBuilder {
  @Override
  public void configure() {
    //

    from("direct:commodity") // Commodity Model
    //from("{{timer-endpoint}}")
            .bean(CommodityService::new)
            //.log(LoggingLevel.INFO, "Sending commodity ${body}")
            .removeHeaders("*")
            //.log(LoggingLevel.INFO, "${body}")
            .split(body())
              .marshal().json(JsonLibrary.Jackson)
              .setHeader(KafkaConstants.KEY, jsonpath("$.name"))
              //.to("{{kafka-endpoint}}")
            .end() // end split
            .marshal().json(JsonLibrary.Jackson);
            // mandatory when rest dsl is used

  }
}
