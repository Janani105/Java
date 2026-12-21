package day3;
import java.util.Scanner;
public class array {
    public static void main(String[] args) {
    	int n = 4;
    	Scanner sc = new Scanner(System.in);
        int[] a = new int[n];
        System.out.println("Enter 5 numbers:");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        for (int i:a) {
            System.out.println(i+" ");
        }
    }
}