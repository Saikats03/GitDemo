import java.util.*;
public class Pratice{
    public static void main(String[] args) {
        int n;
    int fact = 1;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter any no.");
    n = sc.nextInt();
    for(int i=1;i<=n;i++){
        fact *=i;
    }
    System.out.print("The factiorial of the given no is:");
    System.out.println(fact);
    }
    
}