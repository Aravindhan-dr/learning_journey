import java.util.*;
public class PalindromeReverseString {
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        System.out.println("Enter a string:");
        String peru=in.nextLine();
        String rev="";
        for(int i=peru.length()-1;i>=0;i--){
            rev+=peru.charAt(i);
        }
        System.out.println("The reverse of the string is: "+ rev);
        if(peru.equals(rev)){
            System.out.println("The String is a palindrome");
        }else{
            System.out.println("The String is not a palindrome");
        }
    }
}
