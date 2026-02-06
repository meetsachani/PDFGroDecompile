package oOOO0O0O.oO0oooOo;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* renamed from: oOOO0O0O.oO0oooOo.o00oO0o  reason: case insensitive filesystem */
public abstract class C8880o00oO0o {
    private static final Map localeCache = new HashMap();

    static {
        if (!"en".equalsIgnoreCase(Locale.getDefault().getLanguage())) {
            Locale[] availableLocales = Locale.getAvailableLocales();
            for (int i = 0; i != availableLocales.length; i++) {
                if ("en".equalsIgnoreCase(availableLocales[i].getLanguage())) {
                    Locale locale = availableLocales[i];
                    return;
                }
            }
        }
        Locale.getDefault();
    }

    public static Date HISPj7KHQ7(Date date) {
        Locale locale = Locale.getDefault();
        if (locale == null) {
            return date;
        }
        Map map = localeCache;
        synchronized (map) {
            try {
                Long l = (Long) map.get(locale);
                if (l == null) {
                    l = Long.valueOf(new SimpleDateFormat("yyyyMMddHHmmssz").parse("19700101000000GMT+00:00").getTime());
                    map.put(locale, l);
                }
                if (l.longValue() == 0) {
                    return date;
                }
                Date date2 = new Date(date.getTime() - l.longValue());
                return date2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
