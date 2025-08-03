package utils;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateUtil {
    public static String timestamp() {
        return new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
    }
}
