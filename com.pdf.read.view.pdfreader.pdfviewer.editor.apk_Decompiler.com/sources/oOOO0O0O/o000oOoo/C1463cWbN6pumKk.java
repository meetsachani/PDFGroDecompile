package oOOO0O0O.o000OoOO;

import android.os.LocaleList;
import java.util.Locale;

/* renamed from: oOOO0O0O.o000OoOO.cWbN6pumKk  reason: case insensitive filesystem */
public final class C1463cWbN6pumKk implements C1460R7N8DF4OVS {
    private final LocaleList mLocaleList;

    public C1463cWbN6pumKk(Object obj) {
        this.mLocaleList = (LocaleList) obj;
    }

    public final String HISPj7KHQ7() {
        return this.mLocaleList.toLanguageTags();
    }

    public final Object Wja3o2vx62() {
        return this.mLocaleList;
    }

    public final boolean equals(Object obj) {
        return this.mLocaleList.equals(((C1460R7N8DF4OVS) obj).Wja3o2vx62());
    }

    public final Locale get(int i) {
        return this.mLocaleList.get(i);
    }

    public final int hashCode() {
        return this.mLocaleList.hashCode();
    }

    public final boolean isEmpty() {
        return this.mLocaleList.isEmpty();
    }

    public final int size() {
        return this.mLocaleList.size();
    }

    public final String toString() {
        return this.mLocaleList.toString();
    }
}
