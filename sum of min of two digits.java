import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner obj = new Scanner(System.in);
        int n = obj.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = obj.nextInt();
        }
        int smallest = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;
        for(int i = 0 ;i<n;i++){
            if(arr[i]<smallest){
                second = smallest;
                smallest = arr[i];
            }
            else if(arr[i]<second&&arr[i]>smallest){
                second = arr[i];
            }
        }int sum = smallest+second;
        System.out.print(sum);
}}