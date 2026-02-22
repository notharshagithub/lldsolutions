public class DoubleRoomPricing implements RoomPricing {

    public Money monthly() {
        return new Money(14000);
    }

    public Money deposit() {
        return new Money(5000);
    }
}
