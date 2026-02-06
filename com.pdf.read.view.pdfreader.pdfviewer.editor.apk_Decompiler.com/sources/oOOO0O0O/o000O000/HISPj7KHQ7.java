package oOOO0O0O.o000O000;

import android.os.LocaleList;
import android.text.style.LocaleSpan;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import oOOO0O0O.o000.Wja3o2vx62;
import oOOO0O0O.o0000ooO.C1396HISPj7KHQ7;
import oOOO0O0O.o0000ooO.C1398Wja3o2vx62;
import oOOO0O0O.o0000ooO.C1399eyd3OXAZgV;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class HISPj7KHQ7 {
    public static final HISPj7KHQ7 HISPj7KHQ7 = new Object();

    public final Object HISPj7KHQ7(C1399eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "localeList");
        ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(eyd3oxazgv, 10));
        Iterator it2 = eyd3oxazgv.iterator();
        while (it2.hasNext()) {
            C1398Wja3o2vx62 wja3o2vx62 = (C1398Wja3o2vx62) it2.next();
            C8255OooO0o0.OooOOO0(wja3o2vx62, "<this>");
            arrayList.add(((C1396HISPj7KHQ7) wja3o2vx62.HISPj7KHQ7()).HISPj7KHQ7());
        }
        Object[] array = arrayList.toArray(new Locale[0]);
        if (array != null) {
            Locale[] localeArr = (Locale[]) array;
            return new LocaleSpan(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    public final void Wja3o2vx62(Wja3o2vx62 wja3o2vx62, C1399eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "textPaint");
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "localeList");
        ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(eyd3oxazgv, 10));
        Iterator it2 = eyd3oxazgv.iterator();
        while (it2.hasNext()) {
            C1398Wja3o2vx62 wja3o2vx622 = (C1398Wja3o2vx62) it2.next();
            C8255OooO0o0.OooOOO0(wja3o2vx622, "<this>");
            arrayList.add(((C1396HISPj7KHQ7) wja3o2vx622.HISPj7KHQ7()).HISPj7KHQ7());
        }
        Object[] array = arrayList.toArray(new Locale[0]);
        if (array != null) {
            Locale[] localeArr = (Locale[]) array;
            wja3o2vx62.setTextLocales(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }
}
