import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        if (n < 2) {
            System.out.println(-1);
            return;
        }

        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();

            if (x < smallest) {
                secondSmallest = smallest;
                smallest = x;
            } else if (x < secondSmallest && x != smallest) {
                secondSmallest = x;
            }
        }

        if (secondSmallest == Integer.MAX_VALUE) {
            System.out.println(-1);
        } else {
            System.out.println(secondSmallest);
        }
    }
}
