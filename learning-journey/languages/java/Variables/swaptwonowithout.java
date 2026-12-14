import java.util.*;
public class swaptwonowithout {
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
    System.out.println("Enter the first number: ");
    int num1=in.nextInt();
    System.out.println("Enter the second number: ");
    int num2=in.nextInt();
    System.out.println("Before swapping: num1= "+num1+" num2= "+num2);
    num1=num1+num2;
    num2=num1-num2;
    num1=num1-num2;
    System.out.println("After swapping: num1= "+num1+" num2= "+num2);
}
}
/*swapping using xor
import java.util.*;
int x = 10, y = 20;
x = x ^ y;
y = x ^ y;
x = x ^ y; // x is now 20, y is now 10
 */