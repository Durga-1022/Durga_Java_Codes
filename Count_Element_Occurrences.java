import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        int n = obj.nextInt();
        int k = obj.nextInt();
        int []a1 = new int[n];
        for(int i=0;i<n;i++){
            a1[i] = obj.nextInt();
        }
        int c=0;
        for(int i=0;i<n;i++){
            if(k==a1[i]){
                c++;
            }
        }
        if(c>0){
            System.out.print(c);
        }else{
            System.out.print("-1");
        }
    }
}