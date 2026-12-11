import java.util.*;
public class Main{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i = 0 ; i<n ; i++){
            arr[i] = sc.nextInt();
        }
        int min = Integer.MAX_VALUE;
        int sec = Integer.MAX_VALUE;
        for(int i = 0 ; i<n;i++){
            if(arr[i]<min){
                sec = min;
                min = arr[i];
            }else if(arr[i]<sec&&arr[i]>min){
                sec = arr[i];
            }
        }System.out.print(sec==Integer.MAX_VALUE?-1:sec);
    }
}