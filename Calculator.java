import java.util.*;
    public class Calculator{
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the 1st number");
            int num1= sc.nextInt();
            System.out.println("Enter the 2nd number");
            int num2= sc.nextInt();
            System.out.println("Select an operator");
            System.out.println("1.Addition +");
            System.out.println("2.Subtraction -");
            System.out.println("3.Multiplication *");
            System.out.println("4.Division /");
            int operator = sc.nextInt();
            switch(operator){
                case 1: int num3=num1+num2;
                System.out.println(num3);
                break;
                case 2: int num4=num1-num2;
                System.out.println(num4);
                break;
                case 3: int num5=num1*num2;
                System.out.println(num5);
                break;
                case 4: int num6=num1/num2;
                System.out.println(num6);
                break;
                default: System.out.println("Wrong choice plz enter correct choice!");
            }
        }
    }