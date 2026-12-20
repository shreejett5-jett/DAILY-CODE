import java.util.Scanner;

class InsertArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a[] = {10, 20, 30, 40, 50};

        int b[] = new int[a.length + 1];

        System.out.println("Enter the element:");
        int element = sc.nextInt();

        System.out.println("Enter the position (0 to 5):");
        int pos = sc.nextInt();

        for(int i = 0; i < pos; i++) {
            b[i] = a[i];
        }

        b[pos] = element;

        for(int i = pos; i < a.length; i++) {
            b[i + 1] = a[i];
        }

        System.out.println("Array after insertion:");

        for(int i = 0; i < b.length; i++) {
            System.out.print(b[i] + " ");
        }

        sc.close();
    }
}