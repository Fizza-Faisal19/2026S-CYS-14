import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter customer id: ");
        int id = sc.nextInt();
        System.out.println("Enter customer name: ");
        String name = sc.next();
        customers cs = new  customers(id, name);
        sc.nextLine();
        System.out.println("Enter product id: ");
        int product = sc.nextInt();
        System.out.println("Enter product name: ");
        String productName = sc.next();
        System.out.println("Enter quantity: ");
        int quantity = sc.nextInt();
        System.out.println("Enter price: ");
        int price = sc.nextInt();
        products pr = new products(product,productName,quantity,price);

        System.out.println("\nEnter 2nd product id(2): ");
        int product1 = sc.nextInt();
        System.out.println("Enter product name(2): ");
        String productName1 = sc.next();
        System.out.println("Enter quantity(2): ");
        int quantity1 = sc.nextInt();
        System.out.println("Enter price(2): ");
        int price1 = sc.nextInt();
        products pr1 = new products(product1,productName1,quantity1,price1);


        shopping_cart cart = new shopping_cart();
        cart.addProduct(pr);
        cart.addProduct(pr1);
        System.out.println("\ncustomer information");
        cs.display_customer();
        System.out.println("\nShopping cart");
        cart.display_cart();

    }
}