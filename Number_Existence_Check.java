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
        boolean flag =false;
        for(int i=0;i<n;i++){
            if(k==a1[i]){
                flag =true;
            }
        }
        if(flag){
            System.out.print("yes");
        }else{
            System.out.print("no");
        }
    }
}