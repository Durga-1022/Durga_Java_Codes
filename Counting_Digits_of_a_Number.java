import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        long n = obj.nextLong();
        int cnt=0;
        while(n>0){
            int dig =(int)n%10;
            cnt++;
            n/=10;
        }
        System.out.print(cnt);
    }
}