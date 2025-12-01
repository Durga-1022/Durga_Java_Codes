import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        int n = obj.nextInt();
        int res =1;
        while(res<=n){
            res*=2;
        }
        System.out.print(res);
    }
}