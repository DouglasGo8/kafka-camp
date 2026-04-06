package section06.starter.app.service;

import lombok.NoArgsConstructor;
import org.apache.camel.Handler;

import java.time.LocalDateTime;
import java.util.concurrent.ThreadLocalRandom;

@NoArgsConstructor
public class QuoteService {

  @Handler
  public String quotes() {
    var quotes = new String[]{"Diablo Immortal", "Diablo iV", "League of Legends", "COD"};
    return quotes[ThreadLocalRandom.current().nextInt(0, quotes.length)] + " at " + LocalDateTime.now();
  }
}
