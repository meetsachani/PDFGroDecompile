package oOOO0O0O.o000OoOO;

import android.os.LocaleList;
import java.util.Locale;

/* renamed from: oOOO0O0O.o000OoOO.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C1456BsUTWEAMAI {
    private static final C1456BsUTWEAMAI sEmptyLocaleList = new C1456BsUTWEAMAI(new C1463cWbN6pumKk(new LocaleList(new Locale[0])));
    private final C1460R7N8DF4OVS mImpl;

    public C1456BsUTWEAMAI(C1463cWbN6pumKk cwbn6pumkk) {
        this.mImpl = cwbn6pumkk;
    }

    public static C1456BsUTWEAMAI HISPj7KHQ7(String str) {
        if (str == null || str.isEmpty()) {
            return sEmptyLocaleList;
        }
        String[] split = str.split(",", -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i = 0; i < length; i++) {
            String str2 = split[i];
            int i2 = C1457DxDJysLV5r.HISPj7KHQ7;
            localeArr[i] = Locale.forLanguageTag(str2);
        }
        return new C1456BsUTWEAMAI(new C1463cWbN6pumKk(new LocaleList(localeArr)));
    }

    public static C1456BsUTWEAMAI eyd3OXAZgV() {
        return sEmptyLocaleList;
    }

    public final int BsUTWEAMAI() {
        return this.mImpl.size();
    }

    public final boolean DxDJysLV5r() {
        return this.mImpl.isEmpty();
    }

    public final String R7N8DF4OVS() {
        return this.mImpl.HISPj7KHQ7();
    }

    public final Locale Wja3o2vx62(int i) {
        return this.mImpl.get(i);
    }

    public final Object cWbN6pumKk() {
        return this.mImpl.Wja3o2vx62();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1456BsUTWEAMAI) && this.mImpl.equals(((C1456BsUTWEAMAI) obj).mImpl);
    }

    public final int hashCode() {
        return this.mImpl.hashCode();
    }

    public final String toString() {
        return this.mImpl.toString();
    }
}
