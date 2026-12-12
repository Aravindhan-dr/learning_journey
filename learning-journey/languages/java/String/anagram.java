import java.util.*;
public class anagram {
    public static void main(String[] args){
        Scanner on=new Scanner(System.in);
        System.out.println("Enter the first string:");
        String peru1=on.nextLine();
        System.out.println("Enter the second string:");
        String peru2=on.nextLine();
        // Logic to check if the strings are anagrams
        // Convert both strings to lowercase and remove spaces
        String str1=peru1.toLowerCase();
        String str2=peru2.toLowerCase();
        if(str1.length()==str2.length()){
            char[] arey1=str1.toCharArray();
            char[] arey2=str2.toCharArray();
            Arrays.sort(arey1);
            Arrays.sort(arey2);
            boolean result=Arrays.equals(arey1, arey2);
            if(result){
                System.out.println(peru1+" and "+peru2+" are anagrams");
            }
            else{
                System.out.println(peru1+" and "+peru2+" are not anagrams");
            }
        }
        else{System.out.println(peru1+" and "+peru2+" are not anagrams");}
    }
}
