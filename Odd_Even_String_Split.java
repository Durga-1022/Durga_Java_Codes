import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        String s = obj.next();
        char []s1 = new char[s.length()];
        char []s2 = new char[s.length()];
        int k=0,l=0;
        for(int i=0;i<s.length();i++){
            if((i+1)%2!=0){
                s1[l++]=s.charAt(i);
            }else{
                s2[k++]=s.charAt(i);
            }
        }
        for(int i=0;i<l;i++){
            System.out.print(s1[i]);
        }
        System.out.print(" ");
        for(int j=0;j<k;j++){
            System.out.print(s2[j]);
        }
    }
}