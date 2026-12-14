/*import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        String a=in.nextLine();
        String compressed="";
        int count=1;
        for (int i=0;i<a.length();i++) {
            if (a.length()>i+1 && a.charAt(i) == a.charAt(i + 1)){
                count++;
            } else {
                compressed+=a.charAt(i)+String.valueOf(count);
                count=1;
            }
        }
        System.out.print(compressed);
    }
}
*/import java.util.*;
public class countvowels{
public static void main(String[] args){
    Scanner in=new Scanner(System.in);
    System.out.println("Enter a string: ");
    String peru=in.nextLine();
    int count=0;
    for(int i=0;i<peru.length();i++){
        String lcase=peru.toLowerCase();
        char oruletter=lcase.charAt(i);
        if(oruletter=='a'||oruletter=='e'||oruletter=='i'||oruletter=='o'||oruletter=='u'){
            count++;
        }
    }
    System.out.println("The number of vowels in the string is: "+ count);
}}