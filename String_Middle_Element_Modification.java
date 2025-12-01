import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        String s = obj.next();
        int n = s.length();
        char[] arr = new char[n];
        for(int i=0;i<n;i++){
            arr[i] = s.charAt(i);
        }
        int mid =n/2;
        int mid1 = n/2 -1;
        if(n%2!=0){
            arr[mid]='*';
        }else{
            arr[mid]='*';
            arr[mid1]='*';
        }
        for(int i=0;i<n;i++){
            System.out.print(arr[i]);
        }
    }
}