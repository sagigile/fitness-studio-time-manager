package management;


import Exception.DuplicateClientException;
import Exception.InvalidAgeException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;

public class CalculateTime {

    // Private static variable to hold the single instance
    private static CalculateTime instance;

    // Private constructor to prevent instantiation
    private CalculateTime() {}

    // Public method to provide access to the single instance
    public static CalculateTime getInstance() {
        if (instance == null) {
            synchronized (CalculateTime.class) {
                if (instance == null) {
                    instance = new CalculateTime();
                }
            }
        }
        return instance;
    }

    // Method to calculate age
    public int calculateAge(String dateOfBirth) throws InvalidAgeException, DuplicateClientException {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate birthDate = LocalDate.parse(dateOfBirth, formatter);

        // Extract day, month, and year as integers
        int day = birthDate.getDayOfMonth();
        int month = birthDate.getMonthValue();
        int year = birthDate.getYear();

        LocalDate currentDate = LocalDate.now();
        int age = currentDate.getYear() - year;

        // Check if the birthday has not occurred yet this year
        if (currentDate.isBefore(LocalDate.of(currentDate.getYear(), month, day))) {
            age--;
        }

        return age;
    }

    // Method to calculate session time as an integer from reference
    public int calculateSessionTime(String sessionDateTime) {
        try {
            // Define the formatter for parsing the date and time
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

            // Parse the input session date and time
            LocalDateTime sessionDateTimeObj = LocalDateTime.parse(sessionDateTime, formatter);

            // Define a reference point (e.g., 01-01-1970 00:00)
            LocalDateTime referenceDateTime = LocalDateTime.of(1970, 1, 1, 0, 0);

            // Calculate the total minutes from the reference date to the session date
            long totalMinutes = ChronoUnit.MINUTES.between(referenceDateTime, sessionDateTimeObj);

            // Return the result as an integer
            return Math.toIntExact(totalMinutes);

        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Invalid date-time format. Expected format is dd-MM-yyyy HH:mm.", e);
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException("The total minutes exceed the range of an int.", e);
        }
    }

    public boolean inTheFuture(String sessionDateTime){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        LocalDate date = LocalDate.parse(sessionDateTime, formatter);
        LocalDate now = LocalDate.now();
        return date.isBefore(now);
    }
    //date with T format
    public String convertDateFormat1(String inputDate) {
        DateTimeFormatter sourceFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        DateTimeFormatter targetFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm");

        LocalDateTime dateTime = LocalDateTime.parse(inputDate, sourceFormatter);
        return dateTime.format(targetFormatter);
    }
    public String convertDateFormat2(String inputDate) {
        DateTimeFormatter sourceFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        DateTimeFormatter targetFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        LocalDate dateTime = LocalDate.parse(inputDate, sourceFormatter);
        return dateTime.format(targetFormatter);
    }
    public String convertDateFormat3(String inputDate) {
        DateTimeFormatter sourceFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        DateTimeFormatter targetFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        LocalDateTime dateTime = LocalDateTime.parse(inputDate, sourceFormatter);
        return dateTime.format(targetFormatter);
    }

}



