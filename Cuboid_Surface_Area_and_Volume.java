import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        int l = obj.nextInt();
        int b = obj.nextInt();
        int h = obj.nextInt();
        int area = 2 * ((l*b)+(b*h)+(l*h));
        int volume = l*b*h;
        System.out.println(area + " " + volume);
    }
}