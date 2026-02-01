package domain.model;

import java.time.Instant;
import java.util.UUID;

/**
 * Immutable domain message - keeps only semantic facts.
 * Zero transport words (topic, queue, routing key) - those belong in infrastructure.
 */
public record Message<C>(
    String id,
    DomainEventType type,
    Channel channel,
    Instant occurredAt,
    String correlationId,
    C content
) {
    /** Compact constructor - auto-generates id and timestamp if not provided */
    public Message {
        if (id == null) id = UUID.randomUUID().toString();
        if (occurredAt == null) occurredAt = Instant.now();
    }

    /** Convenience factory - minimal required fields */
    public static <C> Message<C> of(DomainEventType type, C content) {
        return new Message<>(null, type, null, null, null, content);
    }

    /** Factory with channel */
    public static <C> Message<C> of(DomainEventType type, Channel channel, C content) {
        return new Message<>(null, type, channel, null, null, content);
    }

    /** Factory with correlation tracking */
    public static <C> Message<C> of(DomainEventType type, Channel channel, C content, String correlationId) {
        return new Message<>(null, type, channel, null, correlationId, content);
    }

    /** Create a correlated follow-up message */
    public <T> Message<T> correlate(DomainEventType newType, T newContent) {
        return new Message<>(null, newType, this.channel, null, this.id, newContent);
    }
}
