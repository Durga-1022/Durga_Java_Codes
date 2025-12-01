import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        int []arr = new int[10];
        for(int i=0;i<10;i++){
            arr[i] = obj.nextInt();
        }
        int min = Integer.MAX_VALUE;
        for(int i=0;i<10;i++){
            if(arr[i]<min){
                min = arr[i];
            }else{
                continue;
            }
        }
        System.out.print(min);
    }
}