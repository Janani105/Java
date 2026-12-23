
package day6;

import java.util.regex.*;

public class regex {
    public static void main(String[] args) {

        String s = "hello java1234@#$";

        Pattern p = Pattern.compile("[0-9]");
        Pattern p1 = Pattern.compile("[a-zA-Z]");
        Pattern p2 = Pattern.compile("[^a-zA-Z0-9\\s]");

        Matcher m = p.matcher(s);
        Matcher m1 = p1.matcher(s);
        Matcher m2 = p2.matcher(s);

        int num = 0;
        int alpha = 0;
        int special = 0;

        while(m.find()) {
            num++;
        }

        while(m1.find()) {
            alpha++;
        }

        while(m2.find()) {
            special++;
        }

        System.out.println("Numbers: " + num);
        System.out.println("Alphabets: " + alpha);
        System.out.println("Special Characters: " + special);
    }
}
