package oOOO0O0O.o0O0o0o;

import com.fasterxml.jackson.core.JsonFactory;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0O0o0o.OooO00o  reason: case insensitive filesystem */
public abstract class C3850OooO00o {
    public static final JsonFactory HISPj7KHQ7 = new JsonFactory();

    /* renamed from: b  reason: collision with root package name */
    private static final TimeZone f4117b = TimeZone.getTimeZone("UTC");
    private static final int c = "yyyy-MM-dd'T'HH:mm:ss'Z'".replace("'", "").length();
    private static final int d = "yyyy-MM-dd".replace("'", "").length();

    public static String HISPj7KHQ7(Date date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.ENGLISH);
        simpleDateFormat.setCalendar(new GregorianCalendar(f4117b));
        return simpleDateFormat.format(date);
    }

    public static Date Wja3o2vx62(String str) {
        SimpleDateFormat simpleDateFormat;
        int length = str.length();
        if (length == c) {
            simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.ENGLISH);
        } else if (length == d) {
            simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);
        } else {
            throw new ParseException(C2371HISPj7KHQ7.OooOOO0("timestamp has unexpected format: '", str, "'").toString(), 0);
        }
        simpleDateFormat.setCalendar(new GregorianCalendar(f4117b));
        return simpleDateFormat.parse(str);
    }
}
