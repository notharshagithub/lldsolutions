public class LaundryAddOnPricing implements AddOnPricing {

    public Money monthly() {
        return new Money(1000);
    }

    public Money deposit() {
        return new Money(0);
    }
}
