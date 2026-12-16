import java.util.Scanner;

public class LCM {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.println("Enter a: ");
int a = sc.nextInt();
System.out.println("Enter b: ");
int b = sc.nextInt();
int max;
if (a > b) {
max = a;
}
else {
max = b;
}
int original = max;
while(max%a!=0 || max%b!=0) {
max += original;
}
System.out.println("LCM = " + max);
sc.close();
}
}