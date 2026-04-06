package section06.starter.app.messaging.producer;

import lombok.NoArgsConstructor;
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.component.kafka.KafkaConstants;
import org.springframework.stereotype.Component;
import section06.starter.app.service.QuoteService;

@Component
@NoArgsConstructor
public class ProducerMessage extends RouteBuilder {
  @Override
  public void configure() {
    //
    from("{{timer-endpoint}}")
      //.transform(simple("My Message at ${date:now:yyyyMMdd HH:mm:ss}"))
      .transform(method(QuoteService.class))
      .setHeader(KafkaConstants.KEY, simple("key-${random(1, 5)}")) // partition randomization
      .to("{{kafka-endpoint}}")
      /*.process(e -> {
              var recordMetadataList = (List<RecordMetadata>) e.getIn().getHeader(recordMedataHeader);
              if (null != recordMetadataList)
                recordMetadataList.forEach(c -> log.info("Receiving new metadata \n" +
                        "Topic - {}\n " +
                        "Offset: {}\n " +
                        "Timestamp: {}\n" +
                        "Partition: {}\n", c.topic(), c.offset(), c.timestamp(), c.partition()));
            });*/
      //.log(LoggingLevel.INFO,"${body}")
    .end();
  }

}
