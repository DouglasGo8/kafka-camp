package section06.starter.jsonapp.service;

import lombok.NoArgsConstructor;
import org.apache.camel.Handler;
import section06.starter.jsonapp.model.Employee;

import java.time.LocalDate;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

@NoArgsConstructor
public class EmployeeService {

  @Handler
  public Employee newEmp() {
    final int day = ThreadLocalRandom.current().nextInt(1, 31);
    final int year = ThreadLocalRandom.current().nextInt(1960, 2010);
    final int month = ThreadLocalRandom.current().nextInt(1, 12);
    //
    return new Employee(UUID.randomUUID().toString(),
            "employee_name_" + ThreadLocalRandom.current().nextInt(100),
            LocalDate.of(year, month, day));
  }
}
