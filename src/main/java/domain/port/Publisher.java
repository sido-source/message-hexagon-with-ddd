package domain.port;

import domain.model.Message;

/**
 * Domain port for publishing messages.
 * Infrastructure adapters implement this with specific transports (JMS, Kafka, etc.)
 */
public interface Publisher {

    <C> void send(Message<C> message);
}
