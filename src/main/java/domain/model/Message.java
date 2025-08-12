package domain.model;


//Keep only semantic facts:
//
//DomainEventType (what happened) – e.g., "order.created.v1".
//Optional Channel (a semantic bucket) – e.g., "order.events" (not a broker topic, just a label).
//id, occurredAt, correlationId, causationId.
//content (your payload).
//Zero transport words like “topic”, “queue”, “routing key”. which should be provided by infrastructure code from yaml properties file

public abstract class Message<C> {
    private final String id = java.util.UUID.randomUUID().toString();
    private final DomainEventType type;
    private final Channel channel;              // optional but handy
    private final java.time.Instant occurredAt = java.time.Instant.now();
    private final String correlationId, causationId;
    private final C content;

    protected Message(DomainEventType type, Channel channel, C content, String corr, String caus){
        this.type = type; this.channel = channel; this.content = content;
        this.correlationId = corr; this.causationId = caus;
    }

    public DomainEventType type(){ return type; }
    public Channel channel(){ return channel; }
    // other getters...
}
