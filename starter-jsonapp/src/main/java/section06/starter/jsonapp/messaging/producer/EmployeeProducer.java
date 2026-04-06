package section06.starter.jsonapp.messaging.producer;

import lombok.NoArgsConstructor;
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.model.dataformat.JsonLibrary;
import org.springframework.stereotype.Component;
import section06.starter.jsonapp.service.EmployeeService;

@Component
@NoArgsConstructor
public class EmployeeProducer extends RouteBuilder {
  @Override
  public void configure() {
    from("{{timer-endpoint}}")
            .transform(method(EmployeeService.class))
            .marshal().json(JsonLibrary.Jackson)
            //.setHeader(KafkaConstants.KEY, constant("my-key"))
            .to("{{kafka-endpoint}}")
            //.log(LoggingLevel.INFO,"${body}")
            /*.process(e -> {
              var recordMetadataList = (List<RecordMetadata>) e.getIn().getHeader(recordMedataHeader);
              if (null != recordMetadataList)
                recordMetadataList.forEach(c -> log.info("Receiving new metadata \n" +
                        "Topic - {}\n " +
                        "Offset: {}\n " +
                        "Timestamp: {}\n" +
                        "Partition: {}\n", c.topic(), c.offset(), c.timestamp(), c.partition()));
            });*/
            .end();
  }
}
