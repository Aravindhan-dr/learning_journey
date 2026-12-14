/*for subtraction instead sum=num1+num2 --> sub=num1-num2
multiply--> mul=num1*num2
divide--> div=num1/num2
for quotient--> quo=num1/num2 1234 means it gives 123 for 10
for remainder--> rem=num1%num2 1234 means it gives 4 for 10*/
import java.util.*;
public class Add2numbers {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int num1 = in.nextInt();
        System.out.print("Enter the second number: ");
        int num2 = in.nextInt();
        int sum = num1 + num2;
        System.out.println("The sum of " + num1 + " and " + num2 + " is: " + sum);
    }
}
