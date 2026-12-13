import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZonedDateTime;


public class TimeInformation {
    public static void main(String[] args) {
        System.out.println("現在の日付: " + LocalDate.now());
        System.out.println("現在の時刻: " + LocalTime.now());
        System.out.println("現在の日時: " + LocalDateTime.now());
        System.out.println("現在の日時（タイムゾーン付き）: " + ZonedDateTime.now());

        //日付指定
        LocalDate specifiedDay = LocalDate.of(2026, 12, 25);
        System.out.println("指定した日付: " + specifiedDay);

        System.out.println("1ヶ月前: " + specifiedDay.minusMonths(1));
        System.out.println("1週間前: " + specifiedDay.minusWeeks(1));
        System.out.println("1日前: " + specifiedDay.minusDays(1));
        System.out.println("1日後: " + specifiedDay.plusDays(1));
        System.out.println("1週間後: " + specifiedDay.plusWeeks(1));
        System.out.println("1ヶ月後: " + specifiedDay.plusMonths(1));

        LocalDate parsedDate = LocalDate.parse("2026-12-25");
        System.out.println("日付: " + parsedDate);

    }
}
