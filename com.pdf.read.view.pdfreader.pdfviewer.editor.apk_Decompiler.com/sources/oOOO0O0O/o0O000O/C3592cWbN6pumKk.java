package oOOO0O0O.o0O000o;

import java.util.Locale;
import java.util.TimeZone;

/* renamed from: oOOO0O0O.o0O000o.cWbN6pumKk  reason: case insensitive filesystem */
public final class C3592cWbN6pumKk {
    private final TimeZone a;

    /* renamed from: b  reason: collision with root package name */
    private final int f4098b;
    private final Locale c;

    public C3592cWbN6pumKk(TimeZone timeZone, boolean z, int i, Locale locale) {
        this.a = timeZone;
        this.f4098b = z ? i | Integer.MIN_VALUE : i;
        this.c = locale;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3592cWbN6pumKk)) {
            return false;
        }
        C3592cWbN6pumKk cwbn6pumkk = (C3592cWbN6pumKk) obj;
        return this.a.equals(cwbn6pumkk.a) && this.f4098b == cwbn6pumkk.f4098b && this.c.equals(cwbn6pumkk.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.f4098b * 31);
    }
}
