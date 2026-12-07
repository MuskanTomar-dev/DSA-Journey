
class Solution {
    public String dayOfTheWeek(int day, int month, int year) {
        String[] days = {
            "Sunday", "Monday", "Tuesday", "Wednesday",
            "Thursday", "Friday", "Saturday"
        };

        return days[java.time.LocalDate
            .of(year, month, day)
            .getDayOfWeek()
            .getValue() % 7];
    }
}
