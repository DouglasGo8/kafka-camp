package kafka.camp.idempotency.model;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Getter
@Builder
@ToString
public class PurchaseRequest {

  private String id;
  private int amount;
  private String prNumber;
  private String currency;


}
