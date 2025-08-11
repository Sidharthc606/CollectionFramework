package org.example;

import java.time.*;
import java.time.format.DateTimeFormatter;

public class DateTimePractice {

    public static void main(String[] args) {
        LocalDate today=LocalDate.now();
        System.out.println("Today: "+today);

        LocalDate date=LocalDate.of(2025,6,19);
        System.out.println("Mocked date: "+date);

        LocalDate newDate=today.plusDays(5);
        System.out.println("New date: "+newDate);

        LocalTime time=LocalTime.now();
        System.out.println("Time: "+time);

        LocalDateTime localDateTime=LocalDateTime.now();

        DateTimeFormatter dateTimeFormatter=DateTimeFormatter.ISO_DATE_TIME;
        System.out.println(dateTimeFormatter.format(localDateTime));

        Instant start=Instant.now();
         try {
             Thread.sleep(2000);
         } catch (InterruptedException e) {
             throw new RuntimeException(e);
         }
        Instant end = Instant.now();
        Duration duration= Duration.between(start,end);
        System.out.println("Duration: "+duration.getNano());
    }
}
