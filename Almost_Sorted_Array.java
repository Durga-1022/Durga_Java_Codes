import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        int index = -1;
        int cnt = 0;
        for (int i = 1; i < n; i++) {
            if (arr[i] <= arr[i - 1]) {
                cnt++;
                index = i; 
            }
        }
        if (cnt == 0) {
            System.out.println("-1");
        } else if (cnt == 1) {
            System.out.println(index-1);
        } else {
            System.out.println("-1"); 
        }
    }
}
