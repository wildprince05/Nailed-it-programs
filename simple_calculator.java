import java.util.*;

public class simple_calculator {
    public static void main(String a[]){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the first number: ");
        int n1=sc.nextInt();

        System.out.println("Enter the second number: ");
        int n2=sc.nextInt();

        System.out.println("Enter the operator(+,-,*,/): ");
        char operator=sc.next().charAt(0);

        int result=0;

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
                }
        }

        System.out.println("The result is: "+result);

        sc.close();
    }
}
