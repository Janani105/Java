package day6;
import java.util.Scanner;
public class rotation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();
        String s2 = sc.nextLine();
        String s3 = s1 + s1;
        if(s1.length() == s2.length() && s3.contains(s2)) {
            System.out.println("Yes");
        }
        else {
            System.out.println("No");
        }
    }
}