package entites;
import java.util.Calendar;
import java.util.Date;
public class DateManipulateur {
	
     
    /**
     * This program demonstrates various date manipulation techniques in Java 
     */
  
    public Date addDays(Date date, int days) {
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.add(Calendar.DATE, days);
        return cal.getTime();
    }
}
