import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long N = sc.nextLong();
        long M = sc.nextLong();

        long product = N * M;

        long s = (long)Math.sqrt(product);

        if(s * s == product) {
            System.out.print("yes");
        } else {
            System.out.print("no");
        }
    }
}
