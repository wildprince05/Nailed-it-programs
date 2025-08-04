import java.nio.channels.Pipe.SourceChannel;
import java.util.Scanner;
public class CompoundInterestCalci {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter the principal amount: ");
        double principal=sc.nextDouble();

        System.out.print("Enter the interest rate(in%): ");
        double interest=sc.nextDouble() / 100;

        System.out.print("Enter the number of interest compound per year: ");
        int compound=sc.nextInt();
        
        System.out.print("Enter the number of years: ");
        int years=sc.nextInt();

        double amount=principal*Math.pow(1+interest/compound,compound*years);
        System.out.print("The final amount is: "+amount);
        sc.close();
    }
}
