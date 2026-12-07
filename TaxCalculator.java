import java.math.BigDecimal;
import java.math.RoundingMode;

public class TaxCalculator {

    public BigDecimal calculateTax(
            ShoppingList list, StateTax stateTax) {

        BigDecimal taxableAmount = list.getTaxableSubtotal();

        return taxableAmount
                .multiply(stateTax.getTaxRate())
                .setScale(2, RoundingMode.HALF_UP);

    } // end calculateTax()

    public BigDecimal calculateFinalTotal(
            ShoppingList list, StateTax stateTax) {

        BigDecimal subtotal = list.getSubtotal();
        BigDecimal tax = calculateTax(list, stateTax);

        return subtotal.add(tax);

    } // end calculateFinalTotal()

} // end TaxCalculator
