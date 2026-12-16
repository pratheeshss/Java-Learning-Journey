import java.util.Scanner;
public class agecitizenship {
    public static void main(String[] args) {
        Scanner Sc = new Scanner(System.in);
        System.out.print("Enter your age:");
        int age = Sc.nextInt();
        System.out.print("Enter 1 for citizen of india and 0 for not:");
        int citizenship = Sc.nextInt();
        if (age >= 18 && citizenship == 1 ){
        System.out.println("Eligible to vote");}
        else {
        System.out.println("Not eligible to vote");}
        Sc.close();
        }
}
   
    
