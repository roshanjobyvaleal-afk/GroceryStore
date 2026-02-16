package testingclassfiles;
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class GroceryStore {

    
    public static double calculateTotal(int[] quantities, int[] prices) {
        double total = 0;

        for (int i = 0; i < prices.length; i++) {
            total += quantities[i] * prices[i];
        }

        
        if (total > 500) {
            System.out.println("10% Discount Applied!");
            total = total - (total * 0.10);
        }

        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] items = {"Rice", "Sugar", "Oil", "Soap", "Milk"};
        int[] prices = {50, 40, 100, 25, 30};
        int[] quantities = new int[5];

        try {
            System.out.println("------ Grocery Store ------");
            System.out.println("Available Items:");

            for (int i = 0; i < items.length; i++) {
                System.out.println(items[i] + " - Rs." + prices[i]);
            }

       
            for (int i = 0; i < items.length; i++) {
                System.out.print("Enter quantity for " + items[i] + ": ");
                quantities[i] = sc.nextInt();
            }

            double finalAmount = calculateTotal(quantities, prices);

            System.out.println("Total Amount to Pay: Rs." + finalAmount);

        
            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

            System.out.println("Purchase Date & Time: " + now.format(format));

        } catch (Exception e) {
            System.out.println("Invalid input! Please enter numbers only.");
        }

        sc.close();
    }
}
