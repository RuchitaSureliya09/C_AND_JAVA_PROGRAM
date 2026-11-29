// Given an array of N integers, and an integer K, find the number of pairs of elements in the
// array whose sum is equal to K.
// e.g. Input: N = 4, K = 6
// arr[] = {1, 5, 7, 1}
// Output: 2
// Explana􀆟on:
// arr[0] + arr[1] = 1 + 5 = 6
// and arr[1] + arr[3] = 5 + 1 = 6.

import java.util.Scanner;

public class Sum_pairsele {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of elements : ");
        int n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("Enter elements : ");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("Enter value of sum : ");
        int k = sc.nextInt();

        int count = 0;

        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (a[i] + a[j] == k) {
                    count++;
                }
            }
        }

        System.out.println("Number of Pairs : " + count);
    }
}