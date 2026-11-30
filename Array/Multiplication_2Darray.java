import java.util.Scanner;

public class Multiplication_2Darray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("please enter same value of n1 and m2");

        System.out.println("Enter number of row(m1) and column(n1) for matrix a : ");
        int m1 = sc.nextInt();
        int n1 = sc.nextInt();

        System.out.println("Enter number of row(m2) and column(n2) for matrix b : ");
        int m2 = sc.nextInt();
        int n2 = sc.nextInt();

        int a[][] = new int[m1][n1];
        int b[][] = new int[m2][n2];
        int c[][] = new int[m1][n2];

        System.out.println("Matrix A :");
        for (int i = 0; i < m1; i++) {
            for (int j = 0; j < n1; j++) {
                System.out.print("Enter element a" + i + j + " : ");
                a[i][j] = sc.nextInt();
            }
        }

        System.out.println("Matrix B :");
        for (int i = 0; i < m1; i++) {
            for (int j = 0; j < n1; j++) {
                System.out.print("Enter element b" + i + j + " : ");
                b[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < m1; i++) {
            for (int j = 0; j < n2; j++) {
                int mul = 0;
                for (int k = 0; k < m2; k++) {
                    mul += a[i][k] * b[k][j];
                }
                c[i][j] = mul;
            }
        }

        System.out.println("\nMultiplication of Matrix A & B :");
        for (int i = 0; i < m1; i++) {
            for (int j = 0; j < n1; j++) {
                System.out.print(c[i][j]+" ");
            }
            System.out.println();
        }
    }
}
