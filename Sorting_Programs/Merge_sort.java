import java.util.Scanner;

public class Merge_sort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of element : ");
        int n = sc.nextInt();

        int a[] = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter element[" + i + "] : ");
            a[i] = sc.nextInt();
        }

        Merge_sort obj = new Merge_sort();
        obj.mergesort(a, 0, n - 1);

        System.out.println("\nAfter Merge sort : ");
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
    }

    void mergesort(int a[], int low, int high) {
        int mid;

        if (low < high) {
            mid = (low + high) / 2;

            mergesort(a, low, mid);
            mergesort(a, mid + 1, high);

            merge(a, low, mid, high);
        }
    }

    void merge(int a[], int low, int mid, int high) {
        int temp[] = new int[50];
        int i, j, k;

        i = low;
        j = mid + 1;
        k = low;

        while (i <= mid && j <= high) {
            if (a[i] < a[j]) {
                temp[k] = a[i];
                i++;
            } else {
                temp[k] = a[j];
                j++;
            }
            k++;
        }

        while (i <= mid) {
            temp[k] = a[i];
            i++;
            k++;
        }

        while (j <= high) {
            temp[k] = a[j];
            j++;
            k++;
        }

        for (i = low; i <= high; i++) {
            a[i] = temp[i];
        }
    }
}
