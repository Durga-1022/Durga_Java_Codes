import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        String s1 = obj.nextLine();
        String s = obj.nextLine();
        int cnt =0;
        int in =0;
        while((in = s1.indexOf(s,in))!=-1){
            cnt++;
            in+=s.length();
        }
        if(cnt==0){
            System.out.println("-1");
        }else{
            System.out.println(cnt);
        }
    }
}