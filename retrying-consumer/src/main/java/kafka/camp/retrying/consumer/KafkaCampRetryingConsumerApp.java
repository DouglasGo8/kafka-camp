package kafka.camp.retrying.consumer;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class KafkaCampRetryingConsumerApp {
  static void main(String[] args) {
    SpringApplication.run(KafkaCampRetryingConsumerApp.class, args);
  }
}
