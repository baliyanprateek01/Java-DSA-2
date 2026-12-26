import java.time.LocalDate;
class Solution {
    public String dayOfTheWeek(int day, int month, int year) {
        LocalDate date=LocalDate.of(year,month,day);
        String ans=date.getDayOfWeek().toString();
        return ans.charAt(0)+ans.substring(1).toLowerCase();
        
        
    }
}