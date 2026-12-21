package day3;
import java.util.Scanner;
public class oddeven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size:");
        int n = sc.nextInt();
        int[] a = new int[n];
        int oddCount = 0;
        int evenCount = 0;
        System.out.println("Enter numbers:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            if (a[i] % 2 != 0) {
                oddCount++;
            } else {
                evenCount++;
            }
        }
        System.out.println("Odd count: " + oddCount);
        System.out.println("Even count: " + evenCount);
    }
}