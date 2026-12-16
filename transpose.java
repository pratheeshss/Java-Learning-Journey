import java.util.Scanner;
public class transpose {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows:");
        int rows = sc.nextInt();
        System.out.print("Enter columns:");
        int columns = sc.nextInt();

        int[][] A = new int[rows][columns];

        System.out.println("Enter matrix:");

        for(int i=0 ; i<rows ; i++){
            for(int j=0 ; j<columns ; j++){
                A[i][j] = sc.nextInt();
            }
        }

         System.out.println("Transpose matrix:");

         for(int i=0 ; i<columns ; i++){
            for(int j=0 ; j<rows ; j++){
                System.out.print(A[j][i] + " ");
            }   
            System.out.println();
         }
         sc.close();
        }
    }