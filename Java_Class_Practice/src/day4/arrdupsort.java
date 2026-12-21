package day4;
public class arrdupsort {
	public static void main(String[] args) {
		int n = 5;
        int[] arr = new int[] {1, 1, 2, 2, 3};
        System.out.println(arr[0]);
        for (int i = 1; i < n; i++) {
            if (arr[i] == arr[i - 1]) {
                continue;
            }
            System.out.println(arr[i]);
        }
    }
}