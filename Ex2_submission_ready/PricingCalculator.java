import java.util.*;

public class PricingCalculator {

    public double subtotal(java.util.List<OrderLine> lines) {
        double sum = 0.0;
        for (OrderLine l : lines) {
            sum += l.item.price * l.qty;
        }
        return sum;
    }
}
