package day7;

import java.time.*;

public class dt {

    public static void main(String[] args) {

        LocalDate t = LocalDate.now();

        LocalDate t1 = LocalDate.of(2026, 12, 20);

        LocalDate t2 = LocalDate.of(2026, 12, 2);

        System.out.println(t.isBefore(t1));

        System.out.println(t.isEqual(t1));

        System.out.println(t.getDayOfMonth() + " " + t.getMonth() + " " + t.getYear());

        System.out.println(t.isAfter(t1));

        System.out.println(t);

    }
}