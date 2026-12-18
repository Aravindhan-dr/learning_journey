import java.util.*;
public class binearsearch{
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++){
            a[i]=in.nextInt();
        }
        int key=in.nextInt();
        int start=0,end=n-1;
        while(start<=end){
            int mid=(start+end)/2;
            if(a[mid]==key){
                System.out.println(key+" Element found at index: "+mid);
             
                return ;
            }else if(a[mid]<key){
                start=mid+1;
            }else{
                end=mid-1;
            }
        }
        System.out.println(key+" Element not found");
    }
}