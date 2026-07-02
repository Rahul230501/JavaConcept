package java8.datatime;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class DateTimeQuestion {

    public static void main(String[] args) {

//    1. Calculate the number of days between today and your next birthday.
        LocalDate nextDOB = LocalDate.of(2027, 05, 23);
        LocalDate today = LocalDate.now();
        long day = ChronoUnit.DAYS.between(today, nextDOB);
        System.out.println(day);

//    2. Find the number of weekends between two given dates.
        LocalDate date1 = LocalDate.of(2026,04,27);
        LocalDate date2 = LocalDate.of(2026,10,27);
        long weeks = ChronoUnit.WEEKS.between(date1,date2);
        System.out.println(weeks);

//   3.Calculate how many Mondays are left in the current year.























//    Find the next leap year from the current year.
//    Calculate the total number of days in the current month.
//    Find the first Sunday of the next month.
//    Calculate the age of a person in years, months, and days.
//    Find the number of working days between two dates.
//    Calculate how many hours are left until midnight.
//    Find the next occurrence of Christmas.
//    Calculate the difference between two LocalDateTime objects in hours and minutes.
//    Find all Friday the 13ths in the current year.
//    Calculate the number of leap years between 2000 and the current year.
//    Find the last day of the current month.
//    Calculate how many days have passed since the beginning of the year.
//    Find the next Monday after a given date.
//    Calculate the number of seconds between two timestamps.
//    Determine whether a given year is a leap year.
//    Find the quarter of the year for the current date.
//    Calculate the number of months between two dates.
//    Find the next occurrence of a specific day of the week (for example, next Wednesday).
//    Calculate the timezone difference between India and New York.
//    Find the current time in multiple time zones.
//    Calculate how many days are remaining until New Year.
//    Find the first working day of the next month.
//    Calculate the duration of a task using Instant and Duration.
//    Find all Sundays in the current month.
//    Calculate the difference between two dates using ChronoUnit.
//    Find the date after adding 100 business days to the current date.
//    Calculate how many Fridays occurred in the current month.
    }
}
