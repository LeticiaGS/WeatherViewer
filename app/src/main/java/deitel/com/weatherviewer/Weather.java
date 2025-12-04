package deitel.com.weatherviewer;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
public class Weather {
    public final String dayOfWeek;
    public final String minTemp;
    public final String maxTemp;
    public final String humidity;
    public final String description;
    public final String iconURL;

    public Weather(long timeStamp, double minTemp, double maxTemp, double humidity, String description, String iconName) {
        NumberFormat numberFormat = NumberFormat.getInstance();
        numberFormat.setMaximumFractionDigits(0);

        this.dayOfWeek   = convertTimeStampToDay(timeStamp);
        this.minTemp     = numberFormat.format(minTemp) + "°C";
        this.maxTemp     = numberFormat.format(maxTemp) + "°C";
        this.humidity    = NumberFormat.getPercentInstance().format(humidity / 100.0);
        this.description = description;
        this.iconURL ="http://openweathermap.org/img/w/" + iconName + ".png";
    }

    // convert timestamp to a day's name (e.g., Monday, Tuesday, ...)
    private static String convertTimeStampToDay(long timeStamp) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(timeStamp * 1000);
        TimeZone tz = TimeZone.getDefault();
        calendar.add(Calendar.MILLISECOND, tz.getOffset(calendar.getTimeInMillis()));

        // SimpleDateFormat com Locale pt_BR para nomes em português
        SimpleDateFormat dateFormatter = new SimpleDateFormat("EEEE", new Locale("pt", "BR"));
        return dateFormatter.format(calendar.getTime());
    }
}
