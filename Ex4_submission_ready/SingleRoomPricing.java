public class SingleRoomPricing implements RoomPricing {

    public Money monthly() {
        return new Money(12000);
    }

    public Money deposit() {
        return new Money(4000);
    }
}
