package kafka.camp.idempotency;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class KafkaCampIdempotencyApp {
  static void main(String[] args) {
    SpringApplication.run(KafkaCampIdempotencyApp.class, args);
  }
}
