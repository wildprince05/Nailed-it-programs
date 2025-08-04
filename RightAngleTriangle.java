import java.util.Scanner;

public class RightAngleTriangle {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        double a;
        double b;
        double c;

        System.out.print("Enter the side a: ");
        a=sc.nextDouble();

        System.out.print("Enter the side b: ");
        b=sc.nextDouble();

        c=Math.sqrt(Math.pow(a,2) + Math.pow(b,2));

        System.out.print("The square root of the right angle triangle is "+c);
        sc.close();
    }
}
