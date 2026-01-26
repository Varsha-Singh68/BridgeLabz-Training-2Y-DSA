package linearsearch_binarysearch;

import java.util.*;

public class LinearBinaryChallenge {

    public static int firstMissingPositive(int[] arr) {
        int n = arr.length;
        boolean[] present = new boolean[n + 1];

        for (int i = 0; i < n; i++) {
            if (arr[i] > 0 && arr[i] <= n) {
                present[arr[i]] = true;
            }
        }

        for (int i = 1; i <= n; i++) {
            if (!present[i]) {
                return i;
            }
        }
        return n + 1;
    }

    public static int binarySearch(int[] arr, int target) {
        int left = 0, right = arr.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] > target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size of list:");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter elements of the list:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int missing = firstMissingPositive(arr);
        System.out.println("First missing positive integer: " + missing);

        Arrays.sort(arr);

        System.out.println("Enter target number to search:");
        int target = sc.nextInt();

        int index = binarySearch(arr, target);
        System.out.println(index);
    }
}

