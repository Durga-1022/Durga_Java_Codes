import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        char c=sc.next().charAt(0);
        int ans=-1;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)==c){
                ans=i+1;
                break;
            }
           
        }
        System.out.print(ans);
    }
}