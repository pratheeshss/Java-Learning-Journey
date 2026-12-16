import java.util.Scanner;

public class ifelse {
    public static void main(String[] args) { 
        Scanner Sc = new Scanner(System.in);
        System.out.print("Enter your marks:");
       int marks = Sc.nextInt();
        
         if (marks >= 35) {
            System.out.println("Pass");}
        else{
            System.out.println("Fail");}
            Sc.close();
        }
         
         }
