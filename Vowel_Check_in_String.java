import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        String s = obj.next();
        String vo = "aeiou";
        boolean flag = false;
        for(int i=0;i<s.length();i++){
            for(int j=0;j<vo.length();j++){
                if(s.charAt(i)==vo.charAt(j)){
                    flag = true;
                }
            }
        }
        if(flag){
            System.out.print("yes");
        }else{
            System.out.print("no");
        }
    }
}