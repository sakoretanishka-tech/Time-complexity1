import java.util.Scanner;

public class TimeComplexity1 {

    static int n ;
    static int[] a;
    //static int n = 10;

   
    static void visit1(int i) {
        if (i >= n) {
            return;
        }
        visit1(2 * i + 1);
        System.out.println(a[i] + " ");
        visit1(2 * i + 2);
    }

    static void visit2(int i) {
        if (i >= n) {
            return;
        }
        visit2(2 * i + 1);
        visit2(2 * i + 2);
        System.out.println("a=" +a[i]);
        System.out.println("i=" +i);
    }
    static void visit3(int i) {
        if (i >= n) {
            return;
        }
        System.out.println("a=" +a[i]);
        System.out.println("i=" +i);
        visit3(2 * i + 1);
        visit3(2 * i + 2);
    }


    static void Search(int key) {
        int i = 0;
        int flag = 0;

        while (i < n) {
            if (a[i] == key) {
                System.out.println("Key found at index " + i);
                //visit(i);
                flag = 1;
                break;
            }
            i++;
        }

        if (flag == 0) {
            System.out.println("Key not found");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of array: ");
        n=sc.nextInt();

        a = new int[n];

        System.out.println("Enter elements in array: ");

            for (int j = 0; j < n; j++) {
                   a[j]= sc.nextInt(); 
             }


        System.out.println("Enter key:");
        int key = sc.nextInt();
       // visit (0);
        Search(key);

        System.out.println("1. visit-print-visit");
        System.out.println("2. visit-visit-print");
        System.out.println("3. print-visit-visit");
        System.out.println("Enter your choice:");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                visit1(0);
                break;
            case 2:
                visit2(0);
                break;
            case 3:
                visit3(0);
                break;
            default: 
            System.out.println("Invalid choice");
                
        }
        sc.close();
    }
}
