import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        String s = obj.nextLine();
        int cnt=0;
        for (char c : s.toCharArray()) {
            cnt++;
        }
        System.out.println(cnt);
    }
}