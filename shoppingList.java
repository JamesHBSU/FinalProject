import java.util.ArrayList;
import java.math.BigDecimal;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class ShoppingList {

    private ArrayList<GroceryItem> items;

    public ShoppingList() {
        items = new ArrayList<>();
    } // end ShoppingList constructor

    public void addItem(GroceryItem item) {

        items.add(item);
        System.out.println("Item added successfully.");

    } // end addItem()

    public void removeItem(int index) {

        if (index >= 0 && index < items.size()) {

            items.remove(index);
            System.out.println("Item removed.");

        } else {

            System.out.println("Invalid item number.");

        } // end if-else

    } // end removeItem()

    public void updateItem(int index, BigDecimal price,
                           int quantity) {

        if (index >= 0 && index < items.size()) {

            GroceryItem item = items.get(index);
            item.setPrice(price);
            item.setQuantity(quantity);

            System.out.println("Item updated.");

        } else {

            System.out.println("Invalid item number.");

        } // end if-else

    } // end updateItem()

    public void displayList() {

        if (items.isEmpty()) {

            System.out.println("Your grocery list is empty.");
            return;

        } // end if

        System.out.println("\n===== GROCERY LIST =====");

        for (int i = 0; i < items.size(); i++) {

            System.out.println((i + 1) + ". " + items.get(i));

        } // end for

        System.out.println("Subtotal: $" + getSubtotal());

    } // end displayList()

    public BigDecimal getSubtotal() {

        BigDecimal subtotal = BigDecimal.ZERO;

        for (GroceryItem item : items) {

            subtotal = subtotal.add(item.getTotalPrice());

        } // end for

        return subtotal;

    } // end getSubtotal()

    public BigDecimal getTaxableSubtotal() {

        BigDecimal subtotal = BigDecimal.ZERO;

        for (GroceryItem item : items) {

            if (item.isTaxable()) {

                subtotal = subtotal.add(item.getTotalPrice());

            } // end if

        } // end for

        return subtotal;

    } // end getTaxableSubtotal()

    public ArrayList<GroceryItem> getItems() {
        return items;
    } // end getItems()

    public void saveList(String filename) {

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(filename, StandardCharsets.UTF_8))) {

            for (GroceryItem item : items) {

                String encodedName = Base64.getEncoder()
                        .encodeToString(item.getName()
                        .getBytes(StandardCharsets.UTF_8));

                writer.write(encodedName + "|" +
                        item.getPrice() + "|" +
                        item.getQuantity() + "|" +
                        item.isTaxable());

                writer.newLine();

            } // end for

            System.out.println("Grocery list saved.");

        } catch (IOException e) {

            System.out.println("Error saving grocery list.");

        } // end try-catch

    } // end saveList()

    public void loadList(String filename) {

        ArrayList<GroceryItem> loadedItems = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new FileReader(filename, StandardCharsets.UTF_8))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if (data.length == 4) {

                    String name = new String(
                            Base64.getDecoder().decode(data[0]),
                            StandardCharsets.UTF_8);

                    BigDecimal price = new BigDecimal(data[1]);
                    int quantity = Integer.parseInt(data[2]);
                    boolean taxable = Boolean.parseBoolean(data[3]);

                    if (price.compareTo(BigDecimal.ZERO) < 0
                            || quantity <= 0) {

                        throw new IllegalArgumentException(
                                "Invalid item data.");

                    } // end if

                    loadedItems.add(new GroceryItem(
                            name, price, quantity, taxable));

                } else {

                    throw new IllegalArgumentException(
                            "Invalid file format.");

                } // end if-else

            } // end while

            items = loadedItems;
            System.out.println("Grocery list loaded.");

        } catch (IOException | IllegalArgumentException e) {

            System.out.println("Unable to load grocery list: "
                    + e.getMessage());

        } // end try-catch

    } // end loadList()

} // end ShoppingList
