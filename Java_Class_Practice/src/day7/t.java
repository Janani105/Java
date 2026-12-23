package day7;

import java.time.*;

public class t {

    public static void main(String[] args) {

        LocalTime t = LocalTime.now();

        LocalTime t1 = LocalTime.of(23,45);

        LocalTime t2 = LocalTime.of(22,30);

        System.out.println(t.plusHours(2));

        System.out.println(t.minusHours(2));

        System.out.println(t.plusMinutes(30));

        System.out.println(t.minusMinutes(30));

        System.out.println(t.plusSeconds(20));

        System.out.println(t.minusSeconds(20));

        System.out.println(t.getHour());

        System.out.println(t.getMinute());

        System.out.println(t.getSecond());

        System.out.println(t.getNano());

        System.out.println(t.isBefore(t1));

        System.out.println(t.equals(t1));

        System.out.println(t.isAfter(t1));

        System.out.println(t.withHour(10));

        System.out.println(t.withMinute(30));

        System.out.println(t.withSecond(45));

        System.out.println(t.withNano(0));

        System.out.println(t.compareTo(t1));

        System.out.println(t);

    }
}