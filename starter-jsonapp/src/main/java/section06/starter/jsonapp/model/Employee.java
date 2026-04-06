package section06.starter.jsonapp.model;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer;

import java.time.LocalDate;


public record Employee(String empId, String empName,
                       @JsonSerialize(using = LocalDateSerializer.class)
                       @JsonDeserialize(using = LocalDateDeserializer.class)
                       LocalDate birthDate) {

}
