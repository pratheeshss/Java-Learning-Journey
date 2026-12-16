import java.util.Scanner; 
    public class posneg{
        public static void main(String[] args) {
            Scanner Sc = new Scanner(System.in);
            System.out.print("Enter your number:");
            int num = Sc.nextInt();
            
             if (num >= 0) {
                System.out.println("Positive");}
            else{
                System.out.println("Negative");}
                Sc.close();
            }   
    }
    

