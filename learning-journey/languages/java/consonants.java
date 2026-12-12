import java.util.*;
public class consonants {
    public static void main(String[] args){
        Scanner in =new Scanner(System.in);
        System.out.println("Enter a string:");
        String peru=in.nextLine();
        int count=0;
        String conso="";
        for(int i=0;i<peru.length();i++){
            String lcase=peru.toLowerCase();
            char oruletter=lcase.charAt(i);
        if(oruletter=='a'||oruletter=='e'||oruletter=='i'||oruletter=='o'||oruletter=='u'){
            count++;
        }else{
            conso+=oruletter;
    }
}
System.out.println("The number of vowels in the string is: "+ count);
System.out.println("The consonants in the string are: "+ conso);
    }
}
