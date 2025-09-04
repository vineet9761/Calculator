import java.util.*;
public class calculator{
    public static void main(String args[]){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter 1st No : ");
        int A = input.nextInt();
        System.out.print("Enter 2nd No : ");
        int B = input.nextInt();
        System.out.print("Enter the Operator : ");
        String operator =  input.next();
        switch(operator){
            case "+":
                int  sum = A+B;
                System.out.println("sum : "+sum);
                break;
            case "-":
                int sub = A-B;
                System.out.println("sub : "+sub);  
                break;
            case "/":
                int divide = A/B;
                System.out.println("divide : "+divide);
                break;
            case "*":
                int multiply = A*B;
                System.out.println("multiply : "+multiply);
             default:
             System.out.println("Invalid operator!");           

            
           

            }
        }

    }
