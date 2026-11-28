package kafka.camp.deadletter.topic.model;

public record Invoice(String invoiceNumber, int amount, String currency) {
}
