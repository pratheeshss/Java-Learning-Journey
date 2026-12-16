
import java.util.Scanner;

public class nestedif {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your marks: ");
        int marks = sc.nextInt();
        if (marks >= 35) {
            System.out.println("pass");
            if (marks >= 75) {
                System.out.println("Distinction");
            } else {
                System.out.println("Not a distinction");}
        } else {
            System.out.println("Fail"); }
        sc.close();
    }
}
