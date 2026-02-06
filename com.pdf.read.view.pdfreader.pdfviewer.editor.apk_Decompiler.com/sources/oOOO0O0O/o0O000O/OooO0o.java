package oOOO0O0O.o0O000o;

import com.box.androidsdk.content.utils.FastDateFormat;
import java.text.DateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.SimpleTimeZone;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.o0000Oo0.C1229OooOo0;

public abstract class OooO0o {
    private static final ThreadLocal<DateFormat> a = new C1229OooOo0(5);

    /* renamed from: b  reason: collision with root package name */
    private static final FastDateFormat f4094b = FastDateFormat.a("yyyy-MM-dd'T'HH:mm:ssZ");
    private static final FastDateFormat c = FastDateFormat.a("yyyy-MM-dd");
    private static ConcurrentHashMap<String, TimeZone> d = new ConcurrentHashMap<>(10);

    public static String HISPj7KHQ7(Date date) {
        String a2 = f4094b.a(date);
        return a2.substring(0, 22) + ":" + a2.substring(22);
    }

    public static Date Wja3o2vx62(String str) {
        int parseInt = Integer.parseInt(str.substring(0, 4));
        int parseInt2 = Integer.parseInt(str.substring(5, 7));
        int parseInt3 = Integer.parseInt(str.substring(8, 10));
        int parseInt4 = Integer.parseInt(str.substring(11, 13));
        int parseInt5 = Integer.parseInt(str.substring(14, 16));
        int parseInt6 = Integer.parseInt(str.substring(17, 19));
        String substring = str.substring(19);
        TimeZone timeZone = d.get(substring);
        if (timeZone == null) {
            int parseInt7 = Integer.parseInt(substring.substring(substring.charAt(0) == '+' ? 1 : 0, 3));
            int i = 3600000 * parseInt7;
            int parseInt8 = Integer.parseInt(substring.substring(4)) * 60000;
            timeZone = new SimpleTimeZone(parseInt7 < 0 ? i - parseInt8 : i + parseInt8, substring);
            d.put(substring, timeZone);
        }
        Calendar instance = Calendar.getInstance(timeZone);
        instance.set(14, 0);
        instance.set(parseInt, parseInt2 - 1, parseInt3, parseInt4, parseInt5, parseInt6);
        return instance.getTime();
    }
}
