import java.util.*;

public class simple_calculator {
    public static void main(String a[]){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the first number: ");
        double n1=sc.nextInt();

        System.out.println("Enter the second number: ");
        double n2=sc.nextInt();

        System.out.println("Enter the operator(+,-,*,/): ");
        char operator=sc.next().charAt(0);

        double result=0;

        switch(operator){
            case '+':
                result=n1+n2;
                break;

            case '-':
                result=n1-n2;
                break;

            case '*':
                result=n1*n2;
                break;

            case '/':
                if(n2!=0){
                    result=n1/n2;
                }else{
                    System.out.println("Cannot divide by zero.");
                    return;
                }
            break;
            default:
                System.out.println("Invalid Operator");
                return;
        }

        System.out.println("The result is: "+result);

        sc.close();
    }
}
