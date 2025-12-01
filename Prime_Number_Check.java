import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        int n = obj.nextInt();
        int cnt=0;
        for(int i=1;i<n/2;i++){
            if(n%i==0){
               cnt++; 
            }
        }
        if(cnt>1){
            System.out.print("no");
        }else{
            System.out.print("yes");
        }
    }
}