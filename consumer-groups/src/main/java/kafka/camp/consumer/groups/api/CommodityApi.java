package kafka.camp.consumer.groups.api;

import lombok.NoArgsConstructor;
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.model.rest.RestBindingMode;
import org.springframework.stereotype.Service;

@Service
@NoArgsConstructor
public class CommodityApi extends RouteBuilder {

  @Override
  public void configure() {
    //
    /*restConfiguration()
            .component("netty-http")
            .host("localhost")
            .contextPath("/api/commodity/v1")
            .port(12080)
            .bindingMode(RestBindingMode.json);*/
    //

    //rest().get("/all").to("direct:getAllCommodities");

    //from("rest:get:all")
      //.to("direct:commodity");

    from("netty-http:http://0.0.0.0:8080/commodity/all")
            //.log("${header.id}-received")
            .to("direct:commodity");

  }
}
