import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        int n =obj.nextInt();
        int m = obj.nextInt();
        int d = n-m;
        for(int i=0;i<n;i++){
            if(d%2==0){
                System.out.println("even");
                break;
            }else{
                System.out.println("odd");
                break;
            }
        }
    }
}