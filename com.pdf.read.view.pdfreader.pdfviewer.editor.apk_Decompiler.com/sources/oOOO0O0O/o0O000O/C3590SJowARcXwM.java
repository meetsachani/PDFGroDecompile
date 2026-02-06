package oOOO0O0O.o0O000o;

import com.box.androidsdk.content.utils.FastDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

/* renamed from: oOOO0O0O.o0O000o.SJowARcXwM  reason: case insensitive filesystem */
public final class C3590SJowARcXwM implements C3581DxDJysLV5r {
    private final TimeZone a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f4097b;
    private final Locale c;
    private final int d;
    private final String e;
    private final String f;

    public C3590SJowARcXwM(TimeZone timeZone, boolean z, int i, Locale locale) {
        String str;
        this.a = timeZone;
        this.f4097b = z;
        this.c = locale;
        this.d = i;
        if (z) {
            this.e = FastDateFormat.a(timeZone, false, i, locale);
            str = FastDateFormat.a(timeZone, true, i, locale);
        } else {
            str = null;
            this.e = null;
        }
        this.f = str;
    }

    public final void Wja3o2vx62(Calendar calendar, StringBuffer stringBuffer) {
        String str;
        if (this.f4097b) {
            str = (!this.a.useDaylightTime() || calendar.get(16) == 0) ? this.e : this.f;
        } else {
            TimeZone timeZone = calendar.getTimeZone();
            str = FastDateFormat.a(timeZone, timeZone.useDaylightTime() && calendar.get(16) != 0, this.d, this.c);
        }
        stringBuffer.append(str);
    }

    public final int a() {
        return this.f4097b ? Math.max(this.e.length(), this.f.length()) : this.d == 0 ? 4 : 40;
    }
}
