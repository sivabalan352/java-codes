import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner obj = new Scanner(System.in);
        int n = obj.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = obj.nextInt();
        }
        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for(int i = 0;i<n;i++){
            if(arr[i]>largest){
                second = largest;
                largest = arr[i];
            }else if(arr[i]>second&&arr[i]<=largest){
                second = arr[i];
            }
            
        }second = largest+second;
        System.out.print(second==Integer.MIN_VALUE?-1:second);
    }
}