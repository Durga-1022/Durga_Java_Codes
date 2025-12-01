import java.util.Scanner;
public class Main {
    public static int gcd(int a,int b){
        while(b!=0){
            int temp = b;
            b = a %b;
            a = temp;
        }
        return a;
    }
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        int n = obj.nextInt();
        int m = obj.nextInt();
        int res = gcd(n,m);
        if(m==0){
            System.out.println("-1");
        }else{
             System.out.println(res);
        }
    }
}