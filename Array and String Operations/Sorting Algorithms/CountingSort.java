package sorting_algorithms;
import java.util.Scanner;

public class CountingSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] ages = new int[n];

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            ages[i] = sc.nextInt();
            if (ages[i] < min) min = ages[i];
            if (ages[i] > max) max = ages[i];
        }

        int[] count = new int[max - min + 1];

        for (int age : ages) {
            count[age - min]++;
        }

        for (int i = 1; i < count.length; i++) {
            count[i] += count[i - 1];
        }

        int[] output = new int[n];

        for (int i = n - 1; i >= 0; i--) {
            output[count[ages[i] - min] - 1] = ages[i];
            count[ages[i] - min]--;
        }

        for (int age : output) {
            System.out.print(age + " ");
        }

        sc.close();
    }
}
