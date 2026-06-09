import java.util.Scanner;
public class ShoppingCart {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the item: ");
        String item=sc.nextLine();

        System.out.print("Enter the price: ");
        double price=sc.nextDouble();

        System.out.print("Enter the quantity: ");
        int quantity=sc.nextInt();
        
        String currency="Rs";
        double total=price * quantity;

        System.out.println("The item is "+item+" and quantity is "+quantity);
        System.out.print("The total price is "+currency+" "+ total);
        sc.close();
    }
}
