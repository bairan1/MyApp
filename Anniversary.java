import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Anniversary {
    private String name;
    private LocalDate date;
    private String notes;

    public Anniversary(String name, LocalDate date, String notes) {
        this.name = name;
        this.date = date;
        this.notes = notes;
    }

    public long getDaysUntilNext() {
        LocalDate today = LocalDate.now();
        LocalDate nextAnniversaryDate = date.withYear(today.getYear());

        if (nextAnniversaryDate.isBefore(today)) {
            nextAnniversaryDate = nextAnniversaryDate.plusYears(1);
        }

        return ChronoUnit.DAYS.between(today, nextAnniversaryDate);
    }

    @Override
    public String toString() {
        long daysUntil = getDaysUntilNext();
        String untilMessage = (daysUntil == 0) ? "就是今天！" : "还有 " + daysUntil + " 天";
        return "纪念日: '" + name + "'\n" +
            "  日期: " + date + "\n" +
            "  备注: '" + notes + "'\n" +
            "  距离下一个纪念日: " + untilMessage;
    }
}