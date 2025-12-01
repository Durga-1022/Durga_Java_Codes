import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        String s = obj.next();
        String res ="";
        for(int i=s.length()-1;i>=0;i--){
            res = res+s.charAt(i);
        }
        if(s.equals(res)){
            System.out.print("yes");
        }else{
            System.out.print("no");
        }
    }
}