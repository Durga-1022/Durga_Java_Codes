import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        int n= obj.nextInt();
        int c=0;
        if(n==1){
            System.out.print("no");
        }
        for(int i=2;i<n/2;i++){
            if(n%i==0){
                c++;
                break;
            }
        }
        if(c>0){
            System.out.print("yes");
        }else{
            System.out.print("no");
        }
    }
}