import java.util.*;
public class theatre{
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        long n=in.nextLong();
        long m=in.nextLong();
        long a=in.nextLong();
        long sum=(n+a-1)/a;
        long sum1=(m+a-1)/a;
        System.out.println(sum*sum1);
    }
}