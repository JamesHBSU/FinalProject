import java.math.BigDecimal;

public class StateTax {

    private String stateName;
    private BigDecimal groceryTaxRate;

    public StateTax() {

        stateName = "";
        groceryTaxRate = BigDecimal.ZERO;

    } // end StateTax constructor

    public void setState(String stateName) {

        this.stateName = stateName;

        if (stateName.equalsIgnoreCase("Indiana")) {
            groceryTaxRate = BigDecimal.ZERO;
        } // end if

    } // end setState()

    public void setTaxRate(BigDecimal rate) {

        if (rate.compareTo(BigDecimal.ZERO) < 0
                || rate.compareTo(BigDecimal.ONE) > 0) {

            throw new IllegalArgumentException(
                    "Tax rate must be between 0 and 100 percent.");

        } // end if

        groceryTaxRate = rate;

    } // end setTaxRate()

    public String getStateName() {
        return stateName;
    } // end getStateName()

    public BigDecimal getTaxRate() {
        return groceryTaxRate;
    } // end getTaxRate()

    public boolean hasState() {
        return !stateName.isEmpty();
    } // end hasState()

    public boolean isIndiana() {
        return stateName.equalsIgnoreCase("Indiana");
    } // end isIndiana()

} // end StateTax
