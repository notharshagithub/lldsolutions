import java.util.*;

public class DefaultDiscountCalculator implements DiscountCalculator {

    public double discount(java.util.List<OrderLine> lines, double subtotal) {
        if (subtotal >= 150) return 10.0;
        return 0.0;
    }
}
