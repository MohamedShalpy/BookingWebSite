package Utilities;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DateUtils {
    public static String getFutureDate(int daysAhead) {
        LocalDate futureDate = LocalDate.now().plusDays(daysAhead);
        return futureDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
    }
}
