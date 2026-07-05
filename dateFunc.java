import java.time.LocalDate;

public class dateFunc
{
    public static void main(String[] args)
    {
        LocalDate date = LocalDate.of(2026, 7, 15);

        int day = date.getDayOfMonth();

        System.out.println("Day: " + day);
    }
}