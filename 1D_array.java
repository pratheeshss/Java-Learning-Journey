import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int a[] = new int[100];
        int n, ch, pos, val;

        System.out.print("Enter size: ");
        n = sc.nextInt();

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();

        System.out.println("1.Update");
        System.out.println("2.Add");
        System.out.println("3.Insert");
        System.out.println("4.Delete");
        System.out.println("5.Search");

        System.out.print("Enter choice: ");
        ch = sc.nextInt();

        if (ch == 1) {
            System.out.print("Enter position: ");
            pos = sc.nextInt();
            System.out.print("Enter new value: ");
            val = sc.nextInt();
            a[pos] = val;
        }

        else if (ch == 2) {
            System.out.print("Enter value: ");
            val = sc.nextInt();
            a[n++] = val;
        }

        else if (ch == 3) {
            System.out.print("Enter position: ");
            pos = sc.nextInt();
            System.out.print("Enter value: ");
            val = sc.nextInt();

            for (int i = n; i > pos; i--)
                a[i] = a[i - 1];

            a[pos] = val;
            n++;
        }

        else if (ch == 4) {
            System.out.print("Enter position: ");
            pos = sc.nextInt();

            for (int i = pos; i < n - 1; i++)
                a[i] = a[i + 1];

            n--;
        }

        else if (ch == 5) {
            System.out.print("Enter value: ");
            val = sc.nextInt();
            int found = 0;

            for (int i = 0; i < n; i++) {
                if (a[i] == val) {
                    System.out.println("Found at " + i);
                    found = 1;
                    break;
                }
            }

            if (found == 0)
                System.out.println("Not Found");
        }

        else {
            System.out.println("Invalid choice");
        }

        System.out.println("Final Array:");
        for (int i = 0; i < n; i++)
            System.out.print(a[i] + " ");

        sc.close();
    }
}