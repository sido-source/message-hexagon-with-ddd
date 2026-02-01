package infra.adapter.properties;

import jakarta.jms.Session;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.HashMap;
import java.util.Map;

/**
 * Hierarchical JMS configuration:
 * - Brokers: connection + JmsTemplate + Session defaults
 * - Publishers: reference broker + destination + QoS overrides
 * - Listeners: reference broker + destination + concurrency overrides
 */
@Getter
@Setter
@ConfigurationProperties(prefix = "app.jms")
public class JmsPropertiesCustom {

    /** Named broker configurations - everything nested under broker */
    private Map<String, BrokerProps> brokers = new HashMap<>();

    // ─────────────────────────────────────────────────────────────────
    // Broker-level: contains connection, publishers, listeners
    // ─────────────────────────────────────────────────────────────────
    @Getter
    @Setter
    public static class BrokerProps {
        private String url;
        private String username;
        private String password;
        private String clientId;

        private TemplateProps template = new TemplateProps();
        private SessionProps session = new SessionProps();

        /** Publishers using this broker */
        private Map<String, PublisherProps> publishers = new HashMap<>();

        /** Listeners using this broker */
        private Map<String, ListenerProps> listeners = new HashMap<>();
    }

    // ─────────────────────────────────────────────────────────────────
    // Destination: defined inline in publisher/listener
    // ─────────────────────────────────────────────────────────────────
    @Getter
    @Setter
    public static class DestinationProps {
        /** Physical destination name in broker */
        private String name;
        /** Type: QUEUE or TOPIC */
        private DestinationType type = DestinationType.QUEUE;
    }

    public enum DestinationType {
        QUEUE, TOPIC
    }

    @Getter
    @Setter
    public static class TemplateProps {
        private long receiveTimeout = 1000;
        private boolean explicitQosEnabled = false;
        private int deliveryMode = jakarta.jms.DeliveryMode.PERSISTENT;
        private int priority = jakarta.jms.Message.DEFAULT_PRIORITY;
        private long timeToLive = 0;
    }

    @Getter
    @Setter
    public static class SessionProps {
        private boolean transacted = false;
        private int acknowledgeMode = Session.AUTO_ACKNOWLEDGE;
    }

    // ─────────────────────────────────────────────────────────────────
    // Publisher-level: defines destination inline, overrides QoS
    // ─────────────────────────────────────────────────────────────────
    @Getter
    @Setter
    public static class PublisherProps {
        /** Destination definition (bean created if not exists) */
        private DestinationProps destination = new DestinationProps();

        /** Optional QoS overrides (null = use broker defaults) */
        private Boolean explicitQosEnabled;
        private Integer deliveryMode;
        private Integer priority;
        private Long timeToLive;
    }

    // ─────────────────────────────────────────────────────────────────
    // Listener-level: defines destination inline, overrides concurrency
    // ─────────────────────────────────────────────────────────────────
    @Getter
    @Setter
    public static class ListenerProps {
        /** Destination definition (bean created if not exists) */
        private DestinationProps destination = new DestinationProps();
        private String subscriptionName;

        private int concurrency = 1;
        private int maxConcurrency = 5;
        private boolean durable = false;
        private String selector;
    }
}

