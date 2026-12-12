import java.util.Scanner;



public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // This is what store the names
        String firstItem;
        String secondItem;
        String thirdItem;
        String fourthItem;
        String fifthItem;

        double firstItemPrice;
        double secondItemPrice;
        double thirdItemPrice;
        double fourthItemPrice;
        double fifthItemPrice;

        int discount;
        int tax;

        System.out.println("---=== SHOPPING CART TOTALIZER ===---");
        System.out.println();



        // THIS WILL GET THE ITEMS INFORMATIONS

        // GET ITEM 1 INFORMATION
        System.out.print("Enter Item 1 name: ");
        firstItem = scanner.nextLine();

        System.out.print("Enter Item 1 price: ");
        firstItemPrice = scanner.nextDouble();
        scanner.nextLine();

        // GET ITEM 2 INFORMATION
        System.out.print("Enter Item 2 name: ");
        secondItem = scanner.nextLine();

        System.out.print("Enter Item 2 price: ");
        secondItemPrice = scanner.nextDouble();
        scanner.nextLine();

        // GET ITEM 3 INFORMATION
        System.out.print("Enter Item 3 name: ");
        thirdItem = scanner.nextLine();

        System.out.print("Enter Item 3 price: ");
        thirdItemPrice = scanner.nextDouble();
        scanner.nextLine();

        // GET ITEM 4 INFORMATION
        System.out.print("Enter Item 4 name: ");
        fourthItem = scanner.nextLine();

        System.out.print("Enter Item 4 price: ");
        fourthItemPrice = scanner.nextDouble();
        scanner.nextLine();

        // GET ITEM 5 INFORMATION
        System.out.print("Enter Item 5 name: ");
        fifthItem = scanner.nextLine();

        System.out.print("Enter Item 5 price: ");
        fifthItemPrice = scanner.nextDouble();
        scanner.nextLine();

        // THIS WILL GET THE DISCOUNT/TAX PERCENTAGE
        System.out.print("Enter discount percentage: ");
        discount = scanner.nextInt();

        System.out.print("Enter tax percentage: ");
        tax = scanner.nextInt();

        // CALCULATIONS OF THE 5 ITEMS WITHOUT TAX AND DISCOUNT AKA SUBTOTAL
        double subtotal = firstItemPrice + secondItemPrice + thirdItemPrice + fourthItemPrice + fifthItemPrice;

        // CALCULATE THE DISCOUNT AMOUNT
        double discountAmount = subtotal * (discount / 100.0);

        // CALCULATE THE PRICE AFTER DISCOUNT
        double afterDiscount = subtotal - discountAmount;

        // CALCULATE THE TAX BASED ON THE DISCOUNTED PRICE
        double taxAmount = afterDiscount * (tax / 100.0);

        // CALCULATE THE FINAL TOTAL 
        double finalTotal = afterDiscount + taxAmount;

        // PRINTING/DISPLAY OF THE SCRIPT
        System.out.println();
        System.out.println("-----------=== RECEIPT ===-----------");

        System.out.printf("%s: PHP %.2f%n", firstItem, firstItemPrice);
        System.out.printf("%s: PHP %.2f%n", secondItem, secondItemPrice);
        System.out.printf("%s: PHP %.2f%n", thirdItem, thirdItemPrice);
        System.out.printf("%s: PHP %.2f%n", fourthItem, fourthItemPrice);
        System.out.printf("%s: PHP %.2f%n", fifthItem, fifthItemPrice);

        System.out.println();

        System.out.printf("Subtotal: ............... PHP %.2f%n", subtotal);
        System.out.printf("Discount (%d%%): ......... PHP %.2f%n",
                discount, discountAmount);
        System.out.printf("After Discount: ......... PHP %.2f%n",
                afterDiscount);
        System.out.printf("Tax (%d%%): .............. PHP %.2f%n",
                tax, taxAmount);

        System.out.println();
        System.out.printf("FINAL TOTAL: ............ PHP %.2f%n",
                finalTotal);

        System.out.println();
        System.out.println("--------------------------------------");
        System.out.printf("%25s%n", "Thank You");  // I USED %25s%n TO FORMAT/CENTER THE THANK YOU MESSAGE
        System.out.println("--------------------------------------");

        scanner.close();
    }
}