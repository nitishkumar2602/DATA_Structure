import java.util.Scanner;

public class MergeSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of elements:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the numbers:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Choose sorting order: 1 for Ascending, 2 for Descending");
        int order = sc.nextInt();
        mergeSort(arr, 0, n - 1, order == 1);
        System.out.println("Sorted array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
        System.out.println("Do you want to search a number? (yes/no)");
        String searchChoice = sc.next();
        if (searchChoice.equalsIgnoreCase("yes")) {
            System.out.println("Enter number to search:");
            int key = sc.nextInt();
            int index = linearSearch(arr, key);
            if (index != -1) {
                System.out.println("Number found at position: " + (index + 1));
            } else {
                System.out.println("Number not found.");
            }
        }
        sc.close();
    }

    static void mergeSort(int[] arr, int l, int r, boolean ascending) {
        if (l < r) {
            int m = (l + r) / 2;
            mergeSort(arr, l, m, ascending);
            mergeSort(arr, m + 1, r, ascending);
            merge(arr, l, m, r, ascending);
        }
    }

    static void merge(int[] arr, int l, int m, int r, boolean ascending) {
        int n1 = m - l + 1;
        int n2 = r - m;
        int[] L = new int[n1];
        int[] R = new int[n2];
        for (int i = 0; i < n1; i++)
            L[i] = arr[l + i];
        for (int j = 0; j < n2; j++)
            R[j] = arr[m + 1 + j];
        int i = 0, j = 0, k = l;
        while (i < n1 && j < n2) {
            if ((ascending && L[i] <= R[j]) || (!ascending && L[i] >= R[j])) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }
        while (i < n1) {
            arr[k++] = L[i++];
        }
        while (j < n2) {
            arr[k++] = R[j++];
        }
    }

    static int linearSearch(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key)
                return i;
        }
        return -1;
    }
}


