package kafka.camp.idempotency.service;

import lombok.NoArgsConstructor;
import org.apache.camel.Handler;
import org.springframework.stereotype.Service;
import kafka.camp.idempotency.model.PurchaseRequest;

import java.util.UUID;

@Service
@NoArgsConstructor
public class PurchaseGenerator {


  @Handler
  public PurchaseRequest[] genPurchase() {

    return new PurchaseRequest[]{

            PurchaseRequest.builder()
                    .id(UUID.randomUUID().toString())
                    .prNumber("PR-First")
                    .amount(991)
                    .currency("USD")
                    .build(),

            PurchaseRequest.builder()
                    .id(UUID.randomUUID().toString())
                    .prNumber("PR-Second")
                    .amount(992)
                    .currency("USD")
                    .build(),

            PurchaseRequest.builder()
                    .id(UUID.randomUUID().toString())
                    .prNumber("PR-Third")
                    .amount(993)
                    .currency("USD")
                    .build(),
    };
  }

}
