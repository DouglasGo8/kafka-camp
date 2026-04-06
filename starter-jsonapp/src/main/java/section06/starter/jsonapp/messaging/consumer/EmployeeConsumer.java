package section06.starter.jsonapp.messaging.consumer;

import section06.starter.jsonapp.model.Employee;
import lombok.NoArgsConstructor;
import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
@NoArgsConstructor
public class EmployeeConsumer extends RouteBuilder {
  @Override
  public void configure() {

    from("{{kafka-endpoint}}")
     // ----------------------------------------------------------------
      .log("Message received from Kafka : ${body}-${threadName}")
      .log("    on the topic ${headers[kafka.TOPIC]}")
      .log("    on the partition ${headers[kafka.PARTITION]}")
      .log("    with the offset ${headers[kafka.OFFSET]}")
      .log("    with the key ${headers[kafka.KEY]}")
     // ----------------------------------------------------------------
      .unmarshal()
      .json(Employee.class)
     // ----------------------------------------------------------------
      .log("${body} - ${body.empId}");
  }
}
