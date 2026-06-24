package entities.enums;

public enum EventStatus {

    PLANNING(0),
    CONFIRMED(1),
    SOLD_OUT(2),
    CANCELED(3);

    private int code;

    private EventStatus(int code){
        this.code = code;
    }

    public int getCode() {
        return code;
    }
}
