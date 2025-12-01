import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        double n = obj.nextDouble();
        double m = obj.nextDouble();
        double area = n*m;
        double res = Math.floor(area * 100000) / 100000.0;
        System.out.printf("%.5f",res);
    }
}