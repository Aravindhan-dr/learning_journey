/*java: add pangram checker program

How it works:
1. Reads a string from the user using Scanner.
2. Converts the string to lowercase so uppercase and lowercase letters are treated equally.
3. Loops through every letter from 'a' to 'z' and checks if it exists in the string using indexOf().
4. If any letter returns -1 (missing), it prints "The string is not a pangram" and exits early.
5. If all 26 letters are found, it prints "The string is a pangram".

Example:
- "The quick brown fox jumps over the lazy dog" -> All 'a'-'z' found -> The string is a pangram
- "Hello World" -> Missing 'a' (indexOf('a') == -1) -> The string is not a pangram*/
import java.util.*;
public class pangram {
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        System.out.println("Enter a string:");
        String peru=in.nextLine();
        String str=peru.toLowerCase();
        for(char ch='a';ch<='z';ch++){
            if(str.indexOf(ch)==-1){
                System.out.println("The string is not a pangram");
                return;
            }
        }
            System.out.println("The string is a pangram");
            in.close();
    }
}
