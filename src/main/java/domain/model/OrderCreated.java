package domain.model;

public final class OrderCreated extends Message<OrderCreated.Payload> {
    public record Payload(String orderId, String customerId, long amountCents) {}
    public OrderCreated(Payload p, String corr, String caus) {
        super(OrderEventType.ORDER_CREATED_V1, Channel.ORDER_EVENTS, p, corr, caus);
    }
}
