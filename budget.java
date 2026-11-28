import java.math.BigDecimal;

public class Budget {

    private BigDecimal budgetAmount;

    public void setBudget(BigDecimal amount) {

        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Budget cannot be negative.");
        } // end if

        budgetAmount = amount;

    } // end setBudget()

    public BigDecimal getBudgetAmount() {
        return budgetAmount;
    } // end getBudgetAmount()

    public BigDecimal getRemainingBudget(BigDecimal total) {
        return budgetAmount.subtract(total);
    } // end getRemainingBudget()

    public boolean isOverBudget(BigDecimal total) {
        return total.compareTo(budgetAmount) > 0;
    } // end isOverBudget()

    public boolean hasBudget() {
        return budgetAmount != null;
    } // end hasBudget()

    public void displayBudgetStatus(BigDecimal total) {

        if (!hasBudget()) {
            System.out.println("Please set a budget first.");
            return;
        } // end if

        BigDecimal remaining = getRemainingBudget(total);

        System.out.println("\n===== BUDGET STATUS =====");
        System.out.println("Budget: $" + budgetAmount);
        System.out.println("Total: $" + total);

        if (isOverBudget(total)) {

            System.out.println("You are over budget by $"
                    + remaining.abs());

        } else {

            System.out.println("You have $" + remaining
                    + " remaining.");

        } // end if-else

    } // end displayBudgetStatus()

} // end Budget
