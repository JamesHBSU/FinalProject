
import java.util.Scanner;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class Menu {

    private Scanner input;
    private ShoppingList shoppingList;
    private Budget budget;
    private StateTax stateTax;
    private TaxCalculator taxCalculator;

    // Constructor initializes the program objects
    public Menu() {

        input = new Scanner(System.in);
        shoppingList = new ShoppingList();
        budget = new Budget();
        stateTax = new StateTax();
        taxCalculator = new TaxCalculator();

    } // end Menu constructor

    // Runs the main program menu
    public void run() {

        int choice;

        do {

            displayMenu();
            choice = readInt("Select an option: ");

            switch (choice) {

                case 1:
                    addItem();
                    break;

                case 2:
                    removeItem();
                    break;

                case 3:
                    shoppingList.displayList();
                    break;

                case 4:
                    updateItem();
                    break;

                case 5:
                    setBudget();
                    break;

                case 6:
                    selectState();
                    break;

                case 7:
                    calculateTotal();
                    break;

                case 8:
                    viewBudget();
                    break;

                case 9:
                    shoppingList.saveList("grocerylist.txt");
                    break;

                case 10:
                    shoppingList.loadList("grocerylist.txt");
                    break;

                case 0:
                    System.out.println(
                            "Thank you for using Grocery Budget Planner!");
                    break;

                default:
                    System.out.println("Invalid option.");

            } // end switch

        } while (choice != 0);

    } // end run()

    // Displays the available menu options
    private void displayMenu() {

        System.out.println("\n===== GROCERY BUDGET PLANNER =====");
        System.out.println("1. Add grocery item");
        System.out.println("2. Remove grocery item");
        System.out.println("3. View grocery list");
        System.out.println("4. Update grocery item");
        System.out.println("5. Set shopping budget");
        System.out.println("6. Select state");
        System.out.println("7. Calculate total with tax");
        System.out.println("8. View budget status");
        System.out.println("9. Save grocery list");
        System.out.println("10. Load grocery list");
        System.out.println("0. Exit");

    } // end displayMenu()

    // Adds a new grocery item
    private void addItem() {

        System.out.print("Enter item name: ");
        String name = input.nextLine().trim();

        if (name.isEmpty()) {

            System.out.println("Item name cannot be empty.");
            return;

        } // end if

        BigDecimal price = readMoney("Enter item price: $");

        int quantity = readInt("Enter quantity: ");

        if (quantity <= 0) {

            System.out.println(
                    "Quantity must be greater than zero.");
            return;

        } // end if

        boolean taxable = readYesNo(
                "Is this item taxable? (yes/no): ");

        GroceryItem item = new GroceryItem(
                name, price, quantity, taxable);

        shoppingList.addItem(item);

    } // end addItem()

    // Removes an item from the grocery list
    private void removeItem() {

        shoppingList.displayList();

        if (shoppingList.getItems().isEmpty()) {

            return;

        } // end if

        int number = readInt(
                "Enter item number to remove: ");

        shoppingList.removeItem(number - 1);

    } // end removeItem()

    // Updates the price and quantity of an existing item
    private void updateItem() {

        shoppingList.displayList();

        if (shoppingList.getItems().isEmpty()) {

            return;

        } // end if

        int number = readInt(
                "Enter item number to update: ");

        BigDecimal price = readMoney(
                "Enter new price: $");

        int quantity = readInt(
                "Enter new quantity: ");

        if (quantity <= 0) {

            System.out.println(
                    "Quantity must be greater than zero.");
            return;

        } // end if

        shoppingList.updateItem(
                number - 1, price, quantity);

    } // end updateItem()

    // Sets the user's shopping budget
    private void setBudget() {

        BigDecimal amount = readMoney(
                "Enter your shopping budget: $");

        budget.setBudget(amount);

        System.out.println("Budget set to $" + amount);

    } // end setBudget()

    // Allows the user to select their state and tax rate
    private void selectState() {

        System.out.print("Enter your state: ");
        String state = input.nextLine().trim();

        if (state.isEmpty()) {

            System.out.println("State cannot be empty.");
            return;

        } // end if

        stateTax.setState(state);

        if (stateTax.isIndiana()) {

            System.out.println("Indiana selected.");

            System.out.println(
                    "Qualifying grocery food has a 0% state sales tax.");

        } else {

            System.out.println("State selected: " + state);

            BigDecimal percentage = readMoney(
                    "Enter the applicable grocery tax percentage: ");

            stateTax.setTaxRate(
                    percentage.divide(
                            BigDecimal.valueOf(100),
                            6,
                            RoundingMode.HALF_UP));

        } // end if-else

        System.out.println("Grocery tax rate: "
                + stateTax.getTaxRate()
                .multiply(BigDecimal.valueOf(100))
                .stripTrailingZeros()
                .toPlainString() + "%");

    } // end selectState()

    // Calculates the subtotal, tax, and final grocery cost
    private void calculateTotal() {

        if (!stateTax.hasState()) {

            System.out.println(
                    "Please select a state first.");
            return;

        } // end if

        BigDecimal subtotal = shoppingList.getSubtotal();

        BigDecimal tax = taxCalculator.calculateTax(
                shoppingList, stateTax);

        BigDecimal total = subtotal.add(tax);

        System.out.println("\n===== SHOPPING SUMMARY =====");

        System.out.println(
                "State: " + stateTax.getStateName());

        System.out.println(
                "Subtotal: $" + subtotal);

        System.out.println(
                "Taxable subtotal: $"
                + shoppingList.getTaxableSubtotal());

        System.out.println(
                "Estimated sales tax: $" + tax);

        System.out.println(
                "Final total: $" + total);

        budget.displayBudgetStatus(total);

    } // end calculateTotal()

    // Displays the current budget status
    private void viewBudget() {

        if (!stateTax.hasState()) {

            System.out.println(
                    "Please select a state first.");
            return;

        } // end if

        BigDecimal total = taxCalculator.calculateFinalTotal(
                shoppingList, stateTax);

        budget.displayBudgetStatus(total);

    } // end viewBudget()

    // Reads an integer and validates the user's input
    private int readInt(String message) {

        while (true) {

            System.out.print(message);
            String value = input.nextLine();

            try {

                return Integer.parseInt(value);

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter a valid whole number.");

            } // end try-catch

        } // end while

    } // end readInt()

    // Reads a monetary amount and validates the input
    private BigDecimal readMoney(String message) {

        while (true) {

            System.out.print(message);
            String value = input.nextLine();

            try {

                BigDecimal amount = new BigDecimal(value);

                if (amount.compareTo(BigDecimal.ZERO) < 0
                        || amount.scale() > 2) {

                    System.out.println(
                            "Enter a nonnegative amount with "
                            + "no more than two decimal places.");

                    continue;

                } // end if

                return amount.setScale(2);

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter a valid amount.");

            } // end try-catch

        } // end while

    } // end readMoney()

    // Reads a yes or no response from the user
    private boolean readYesNo(String message) {

        while (true) {

            System.out.print(message);
            String answer = input.nextLine().trim();

            if (answer.equalsIgnoreCase("yes")
                    || answer.equalsIgnoreCase("y")) {

                return true;

            } // end if

            if (answer.equalsIgnoreCase("no")
                    || answer.equalsIgnoreCase("n")) {

                return false;

            } // end if

            System.out.println(
                    "Please enter yes or no.");

        } // end while

    } // end readYesNo()

} // end Menu

