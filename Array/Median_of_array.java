// Given 2 sorted arrays a[] and b[], each of size n, the task is to find the median of the array
// obtained after merging a[] and b[].
// Input: a[] = [1, 12, 15, 26, 38], b[] = [2, 13, 17, 30, 45]
// Output: 16

import java.util.Scanner;

public class Median_of_array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of element for array a : ");
        int n1 = sc.nextInt();
        System.out.println("Enter number of element for array b : ");
        int n2 = sc.nextInt();

        int a[] = new int[n1];
        int b[] = new int[n2];

        System.out.println("Element of array a : ");
        for (int i = 0; i < n1; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("Element of array b : ");
        for (int i = 0; i < n2; i++) {
            b[i] = sc.nextInt();
        }

        int merge[] = new int[n1 + n2];

        for (int i = 0; i < n1; i++)
            merge[i] = a[i];

        for (int i = 0; i < n2; i++)
            merge[a.length + i] = b[i];

        for (int i = 0; i < merge.length - 1; i++) {
            int min = i;

            for (int j = i + 1; j < merge.length; j++) {
                if (merge[j] < merge[min])
                    min = j;
            }

            int temp = merge[i];
            merge[i] = merge[min];
            merge[min] = temp;
        }

        System.out.println("After Merging :");
        for (int i = 0; i < merge.length; i++) {
            System.out.print(merge[i] + "  ");
        }

        float M;

        if (merge.length % 2 == 0) {
            int ind1 = merge[(merge.length / 2) - 1];
            int ind2 = merge[merge.length / 2];

            M = (ind1 + ind2) / 2.0f;
        } else {
            M = merge[(merge.length - 1) / 2];
        }

        System.out.println("\n\nMedian of merging array : " + M);
    }
}
