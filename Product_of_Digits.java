import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        long n = obj.nextLong();
        int pro =1;
        while(n>0){
            int dig = (int)n%10;
            pro *= dig;
            n/=10;
        }
        System.out.println(pro);
    }
}