 
public class InventorySystem {

    public static void main(String[] args) {

        int quantity = 10;
        double price = 500;

        System.out.println("INVENTORY MANAGEMENT SYSTEM");

        // Product 1 validation
        System.out.println("\nProduct 1");

        if (quantity > 0) {
            System.out.println("Quantity is Valid");
            System.out.println("Quantity Accepted");
        } else {
            System.out.println("Quantity is Invalid");
            System.out.println("Quantity Not Accepted");
        }

        if (price > 0) {
            System.out.println("Price is Valid");
            System.out.println("Price Accepted");
        } else {
            System.out.println("Price is Invalid");
            System.out.println("Price Not Accepted");
        }

        // Product 2 validation - repeated code
        System.out.println("\nProduct 2");

        int quantity2 = 10;
        double price2 = 500;

        if (quantity2 > 0) {
            System.out.println("Quantity is Valid");
            System.out.println("Quantity Accepted");
        } else {
            System.out.println("Quantity is Invalid");
            System.out.println("Quantity Not Accepted");
        }

        if (price2 > 0) {
            System.out.println("Price is Valid");
            System.out.println("Price Accepted");
        } else {
            System.out.println("Price is Invalid");
            System.out.println("Price Not Accepted");
        }

        // Product 3 validation - repeated code
        System.out.println("\nProduct 3");

        int quantity3 = -5;
        double price3 = -100;

        if (quantity3 > 0) {
            System.out.println("Quantity is Valid");
            System.out.println("Quantity Accepted");
        } else {
            System.out.println("Quantity is Invalid");
            System.out.println("Quantity Not Accepted");
        }

        if (price3 > 0) {
            System.out.println("Price is Valid");
            System.out.println("Price Accepted");
        } else {
            System.out.println("Price is Invalid");
            System.out.println("Price Not Accepted");
        }
    }
}
