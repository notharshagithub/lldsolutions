import java.util.*;

public interface DiscountCalculator {
    double discount(java.util.List<OrderLine> lines, double subtotal);
}
