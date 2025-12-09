import java.util.*;
public class Eqgrls {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of a");
        int a = sc.nextInt();
        System.out.println("Enter the value of b");
        int b = sc.nextInt();
        if(a==b){
            System.out.println("a=b");
        } 
        else{
            if(a>b){
                System.out.println("a>b");
            }
            else{
            System.out.println("a<b");
            }
         }
    }
}