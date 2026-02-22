public class DefaultTaxCalculator implements TaxCalculator {

    public double tax(double subtotal) {
        return subtotal * 0.05;
    }
}
