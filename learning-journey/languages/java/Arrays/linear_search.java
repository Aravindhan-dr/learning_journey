import java.util.*;
public class linear_search{
    public static void main(String[] args){
        Scanner in=new Scanner(System.in);
        int n=in.nextInt();
        System.out.println("Enter the elements of the array:");
        int arey[]=new int[n];
        for(int i=0;i<n;i++){
            arey[i]=in.nextInt();
        }
        System.out.println("Enter the element to be searched:");
        int target=in.nextInt();
        int index=LinearSearch(arey,target);
        if(index!=-1){
            System.out.println("Element found at index: "+index);
        }
        else{
            System.out.println("Element not found in the array.");
        }
    }
    public static int LinearSearch(int[] arey,int target){
        for(int i=0;i<arey.length;i++){
            if(arey[i]==target){
                return i;
            }
        }
        return -1;
    }
}
