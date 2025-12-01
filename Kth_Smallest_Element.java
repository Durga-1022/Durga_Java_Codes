import java.util.Scanner;
import java.util.Arrays;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        if (k > n) {
            System.out.println("-1");
            return;
        }
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);  
        int count = 1;      
        int prev = arr[0];
        if (k == 1) {
            System.out.println(prev);
            return;
        }
        for (int i = 1; i < n; i++) {
            if (arr[i] != prev) {
                count++;
                prev = arr[i];
                if (count == k) {
                    System.out.println(prev);
                    return;
                }
            }
        }
        System.out.println("-1");
    }
}
