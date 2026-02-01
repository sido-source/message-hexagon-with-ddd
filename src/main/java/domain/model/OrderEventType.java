package domain.model;

public enum OrderEventType implements DomainEventType{
    ORDER_CREATED_V1("order.created.v1");
    private final String v;

    OrderEventType(String v){
        this.v = v;
    }

    public String value(){
        return v;
    }
}