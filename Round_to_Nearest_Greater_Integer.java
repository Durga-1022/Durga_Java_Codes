import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        float n = obj.nextFloat();
        int res = (int)Math.ceil(n);
        System.out.print(res);
    }
}