package domain.model;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * Payload for ORDER_CREATED event.
 */
public record OrderCreated(
    String orderId,
    String customerId,
    BigDecimal amount,
    String currency,
    Instant createdAt
) {
    public OrderCreated(String orderId, String customerId, BigDecimal amount) {
        this(orderId, customerId, amount, "USD", Instant.now());
    }
}