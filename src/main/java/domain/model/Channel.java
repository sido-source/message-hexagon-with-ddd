package domain.model;

public enum Channel {
    ORDER_EVENTS("order.events"),
    PAYMENT_EVENTS("payment.events");

    private final String code;
    Channel(String code) { this.code = code; }
    public String code() { return code; }
}