
import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        String[] arey=new String[n];
        for(int i=0;i<n;i++){
            arey[i]=in.next();
        }
        for(int i=0;i<n;i++){
            if(arey[i].length()>10){
                System.out.println(arey[i].charAt(0)+""+(arey[i].length()-2)+""+arey[i].charAt(arey[i].length()-1));
            }
            else{
                System.out.println(arey[i]);
            }
        }
    }
}
// import java.util.*;

// public class Main {
//     public static void main(String[] args) {
//         Scanner in = new Scanner(System.in);
//         int n = in.nextInt(); 
//         int solvedCount = 0;  
//         for (int i = 0; i < n; i++) {
//             int petya = in.nextInt();
//             int vasya = in.nextInt();
//             int tonya = in.nextInt();
//             if (petya + vasya + tonya >= 2) {
//                 solvedCount++;
//             }
//         }
        
//         System.out.println(solvedCount);
//         in.close();
//     }
// }
// import java.util.*;
// public class Main{
//   public static void main(String[] args){
//     Scanner in=new Scanner(System.in);
//     int w=in.nextInt();
//     if(w>2 && w%2==0){
//       System.out.println("Yes");
//     }
//     else {
//       System.out.println("No");
//     }
//   }
// }

