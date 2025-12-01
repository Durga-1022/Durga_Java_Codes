import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        int n= obj.nextInt();
        int rev=0;
        while(n>0){
            int dig = n%10;
            rev = rev * 10 + dig;
            n/=10;
        }
        System.out.println(rev);
    }
}