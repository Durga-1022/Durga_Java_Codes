import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        char c=sc.next().charAt(0);
        int cnt=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)==c){
                cnt++;
            }
           
        }
        if(cnt>0){
            System.out.print(cnt);
        }else{
            System.out.print("-1");
        }
    }
}