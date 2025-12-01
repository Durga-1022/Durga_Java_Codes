import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        int n = Math.abs(obj.nextInt());
        String s = String.valueOf(n);
        int[] arr = new int[s.length()];
        boolean found = false;
        for (int i = 0; i < s.length(); i++) {
            arr[i] = s.charAt(i) - '0';
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0) {
                if(found){
                    System.out.print(" "); 
                }
                System.out.print(arr[i]);
                found = true;
            }
        }
        if (!found) {
            System.out.print("-1");
        }
    }
}
