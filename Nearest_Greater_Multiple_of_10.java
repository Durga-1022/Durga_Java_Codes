import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        long n = obj.nextLong();
        int result = (int)((n / 10) + 1) * 10;
        System.out.println(result);
    }
}