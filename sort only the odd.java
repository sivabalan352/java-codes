import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner obj = new Scanner(System.in);
        int n = obj.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = obj.nextInt();
        }
        for(int i = 0 ;i<n;i++){
            if(arr[i]%2!=0){
                for(int j =i+1;j<n;j++){
                    if(arr[j]%2!=0&&arr[i]>arr[j]){
                        int temp = arr[i];
                        arr[i] = arr[j];
                        arr[j] = temp;
                    }
                }
            }
        }for(int i = 0 ;i<n;i++){
            System.out.print(" "+arr[i]);
        }
    }
}